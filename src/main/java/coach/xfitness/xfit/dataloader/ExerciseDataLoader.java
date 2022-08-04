package coach.xfitness.xfit.dataloader;

import coach.xfitness.xfit.domain.Equipment;
import coach.xfitness.xfit.domain.Exercise;
import coach.xfitness.xfit.domain.Muscle;
import coach.xfitness.xfit.repository.ExerciseRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ExerciseDataLoader {

    private final ExerciseRepository repository;
    private final ExerciseMapper mapper;

    public ExerciseDataLoader(ExerciseRepository repository, ExerciseMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Bean
    @ConditionalOnProperty("application.dataloader.loadData")
    CommandLineRunner loadData(
            @Value("${application.dataloader.jsonDataPath}") String jsonDataPath) {
        return args -> {
            File exercisesJson = new File(jsonDataPath);

            ObjectMapper objectMapper = new ObjectMapper();
            List<ExerciseDto> exerciseDtoList = objectMapper.readValue(exercisesJson, new TypeReference<>() {
            });

            List<Exercise> exercises = mapper.map(exerciseDtoList);

            bindCommonMuscles(exercises);
            bindCommonEquipment(exercises);

            repository.saveAll(exercises);
        };
    }

    private void bindCommonMuscles(List<Exercise> exercises) {
        Map<String, Muscle> muscleMap = new HashMap<>();

        exercises.forEach(exercise ->
                exercise.getExerciseMuscles().forEach(exerciseMuscle -> {
                    Muscle muscle = exerciseMuscle.getMuscle();
                    String name = muscle.getName();
                    muscleMap.putIfAbsent(name, muscle);

                    muscle = muscleMap.getOrDefault(name, muscle);
                    exerciseMuscle.setMuscle(muscle);
                    exerciseMuscle.setExercise(exercise);
                })
        );
    }

    private void bindCommonEquipment(List<Exercise> exercises) {
        Map<String, Equipment> equipmentMap = new HashMap<>();

        exercises.forEach(exercise -> {
            Set<Equipment> exerciseEquipment = exercise.getEquipment().stream()
                    .map(equipment -> equipmentMap.getOrDefault(equipment.getName(), equipment))
                    .peek(equipment -> equipmentMap.putIfAbsent(equipment.getName(), equipment))
                    .collect(Collectors.toSet());

            exercise.setEquipment(exerciseEquipment);
        });
    }

}
