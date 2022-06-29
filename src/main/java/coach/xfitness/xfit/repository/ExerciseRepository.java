package coach.xfitness.xfit.repository;

import coach.xfitness.xfit.domain.Exercise;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExerciseRepository extends CrudRepository<Exercise, Long> {
    Optional<Exercise> findExerciseByName(String name);
}
