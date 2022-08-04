package coach.xfitness.xfit.model.mapper;

import coach.xfitness.xfit.domain.Equipment;
import coach.xfitness.xfit.domain.Exercise;
import coach.xfitness.xfit.domain.Muscle;
import coach.xfitness.xfit.model.EquipmentModel;
import coach.xfitness.xfit.model.ExerciseModel;
import coach.xfitness.xfit.model.ExerciseSummaryModel;
import coach.xfitness.xfit.model.MuscleModel;
import coach.xfitness.xfit.model.assembler.EquipmentModelAssembler;
import coach.xfitness.xfit.model.assembler.MuscleModelAssembler;
import coach.xfitness.xfit.repository.ExerciseRepository;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class ExerciseModelMapper {

    @Autowired
    private final EquipmentModelAssembler equipmentModelAssembler = new EquipmentModelAssembler();

    @Autowired
    private final MuscleModelAssembler muscleModelAssembler = new MuscleModelAssembler();

    @Mappings({
            @Mapping(target = "primaryMuscles", ignore = true),
            @Mapping(target = "secondaryMuscles", ignore = true),
            @Mapping(
                    target = "equipment", source = "entity.equipment",
                    qualifiedByName = "toEquipmentModels"
            ),
            @Mapping(
                    target = "steps", source = "entity.steps",
                    qualifiedByName = "toLinesList"
            ),
            @Mapping(
                    target = "tips", source = "entity.tips",
                    qualifiedByName = "toLinesList"
            ),
            @Mapping(
                    target = "references", source = "entity.references",
                    qualifiedByName = "toLinesList"
            ),
    })
    public abstract ExerciseModel map(Exercise entity, @MappingTarget ExerciseModel model);

    @AfterMapping
    protected void mapMuscles(Exercise entity, @MappingTarget ExerciseModel model) {
        List<MuscleModel> primaryMuscles = new ArrayList<>();
        List<MuscleModel> secondaryMuscles = new ArrayList<>();

        entity.getExerciseMuscles().forEach(exerciseMuscle -> {
            Muscle muscle = exerciseMuscle.getMuscle();
            MuscleModel muscleModel = muscleModelAssembler.toModel(muscle);
            List<MuscleModel> muscleList = exerciseMuscle.isPrimary()
                    ? primaryMuscles
                    : secondaryMuscles;

            muscleList.add(muscleModel);
        });

        model.setPrimaryMuscles(primaryMuscles);
        model.setSecondaryMuscles(secondaryMuscles);
    }

    @Named("toEquipmentModels")
    protected List<EquipmentModel> toEquipmentModels(Set<Equipment> equipment) {
        return equipment.stream()
                .map(equipmentModelAssembler::toModel)
                .collect(Collectors.toList());
    }

    @Named("toLinesList")
    protected List<String> toLinesList(String string) {
        return string.lines().collect(Collectors.toList());
    }

}
