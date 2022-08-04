package coach.xfitness.xfit.controller;

import coach.xfitness.xfit.domain.Equipment;
import coach.xfitness.xfit.model.EquipmentModel;
import coach.xfitness.xfit.model.assembler.EquipmentModelAssembler;
import coach.xfitness.xfit.repository.EquipmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "api/v1/equipment")
@AllArgsConstructor
public class EquipmentController {
    private final EquipmentRepository equipmentRepository;
    private final EquipmentModelAssembler equipmentModelAssembler;
    private final PagedResourcesAssembler<Equipment> equipmentPagedResourcesAssembler;

    @GetMapping
    public ResponseEntity<PagedModel<EquipmentModel>> getAllEquipment(Pageable pageable) {
        Page<Equipment> equipmentPage = equipmentRepository.findAll(pageable);

        PagedModel<EquipmentModel> equipmentPagedModel = equipmentPagedResourcesAssembler
                .toModel(equipmentPage, equipmentModelAssembler);

        return ResponseEntity.ok(equipmentPagedModel);
    }

    @GetMapping(path = "{name}")
    public ResponseEntity<EquipmentModel> getEquipmentByName(@PathVariable("name") String name) {
        return equipmentRepository.findEquipmentByName(name)
                .map(equipmentModelAssembler::toModel)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
