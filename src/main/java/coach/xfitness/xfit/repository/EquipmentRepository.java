package coach.xfitness.xfit.repository;

import coach.xfitness.xfit.domain.Equipment;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EquipmentRepository extends PagingAndSortingRepository<Equipment, Long> {
    Optional<Equipment> findEquipmentByName(String name);
}
