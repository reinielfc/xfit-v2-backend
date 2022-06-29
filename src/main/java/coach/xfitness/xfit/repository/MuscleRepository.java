package coach.xfitness.xfit.repository;

import coach.xfitness.xfit.domain.Muscle;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MuscleRepository extends CrudRepository<Muscle, Long> {
    Optional<Muscle> findMuscleByName(String name);
}
