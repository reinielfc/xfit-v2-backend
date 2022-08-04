package coach.xfitness.xfit.dataloader;

import coach.xfitness.xfit.domain.Equipment;
import coach.xfitness.xfit.domain.Exercise;
import coach.xfitness.xfit.domain.ExerciseMuscle;
import coach.xfitness.xfit.domain.Muscle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ExerciseMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(
                    target = "exerciseMuscles", source = "dto",
                    qualifiedByName = "toExerciseMuscles",
                    dependsOn = "name"
            ),
            @Mapping(
                    target = "equipment", source = "dto.equipment",
                    qualifiedByName = "toExerciseEquipment",
                    dependsOn = "name"
            ),
            @Mapping(
                    target = "steps", source = "dto.steps",
                    qualifiedByName = "toStringProperty"
            ),
            @Mapping(
                    target = "tips", source = "dto.tips",
                    qualifiedByName = "toStringProperty"
            ),
            @Mapping(
                    target = "references", source = "dto.references",
                    qualifiedByName = "toStringProperty"
            ),
    })
    Exercise map(ExerciseDto dto);

    default List<Exercise> map(Collection<ExerciseDto> dtoList) {
        return dtoList.stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    @Named("toExerciseMuscles")
    default Set<ExerciseMuscle> toExerciseMuscles(ExerciseDto dto) {
        Set<ExerciseMuscle> exerciseMuscles = dto.getPrimaryMuscles().stream()
                .map(String::toLowerCase)
                .map(Muscle::new)
                .map(ExerciseMuscle::new)
                .collect(Collectors.toSet());

        boolean isSecondary = true;
        Set<ExerciseMuscle> secondaryMuscles = dto.getSecondaryMuscles().stream()
                .map(String::toLowerCase)
                .map(Muscle::new)
                .map(muscle -> new ExerciseMuscle(muscle, isSecondary))
                .collect(Collectors.toSet());

        exerciseMuscles.addAll(secondaryMuscles);

        return exerciseMuscles;
    }

    @Named("toExerciseEquipment")
    default Set<Equipment> toExerciseEquipment(Collection<String> equipment) {
        return equipment.stream()
                .map(String::toLowerCase)
                .map(Equipment::new)
                .collect(Collectors.toSet());
    }

    @Named("toStringProperty")
    default String toStringProperty(Collection<String> stringList) {
        return String.join("\n", stringList);
    }
}
