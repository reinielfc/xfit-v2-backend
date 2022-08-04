package coach.xfitness.xfit.repository;

import coach.xfitness.xfit.domain.Equipment;
import coach.xfitness.xfit.domain.Exercise;
import coach.xfitness.xfit.domain.ExerciseMuscle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface ExerciseRepository extends PagingAndSortingRepository<Exercise, Long> {

    Optional<Exercise> findExerciseByName(String name);

    @Query("select e from Exercise e inner join e.exerciseMuscles exerciseMuscles where exerciseMuscles.muscle.name = ?1")
    Page<Exercise> findExerciseByMuscleName(String name, Pageable pageable);

    @Query("select e from Exercise e inner join e.equipment equipment where equipment.name = ?1")
    Page<Exercise> findExerciseByEquipmentName(String name, Pageable pageable);

    @Query("select e from Exercise e")
    Page<ExerciseSummary> getExercisesSummary(Pageable pageable);

    interface ExerciseSummary {
        Long getId();

        String getName();

        String getTitle();

        String getPrimer();

        String getType();

        Set<ExerciseMuscle> getExerciseMuscles();

        Set<Equipment> getEquipment();
    }

}
