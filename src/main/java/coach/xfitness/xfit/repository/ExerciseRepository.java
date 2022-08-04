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
public interface ExerciseRepository extends CrudRepository<Exercise, Long> {
    Optional<Exercise> findExerciseByName(String name);
}
