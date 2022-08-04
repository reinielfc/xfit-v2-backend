package coach.xfitness.xfit.controller;

import coach.xfitness.xfit.domain.Muscle;
import coach.xfitness.xfit.model.MuscleModel;
import coach.xfitness.xfit.model.assembler.MuscleModelAssembler;
import coach.xfitness.xfit.repository.MuscleRepository;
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
@RequestMapping(value = "api/v1/muscle")
@AllArgsConstructor
public class MuscleController {
    private final MuscleRepository muscleRepository;
    private final MuscleModelAssembler muscleModelAssembler;
    private final PagedResourcesAssembler<Muscle> musclePagedResourcesAssembler;

    @GetMapping
    public ResponseEntity<PagedModel<MuscleModel>> getAllMuscles(Pageable pageable) {
        Page<Muscle> musclePage = muscleRepository.findAll(pageable);

        PagedModel<MuscleModel> musclePagedModel = musclePagedResourcesAssembler
                .toModel(musclePage, muscleModelAssembler);

        return ResponseEntity.ok(musclePagedModel);
    }

    @GetMapping(path = "{name}")
    public ResponseEntity<MuscleModel> getMuscleByName(@PathVariable("name") String name) {
        return muscleRepository.findMuscleByName(name)
                .map(muscleModelAssembler::toModel)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
