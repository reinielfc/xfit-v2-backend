package coach.xfitness.xfit.controller;

import coach.xfitness.xfit.domain.Exercise;
import coach.xfitness.xfit.model.ExerciseModel;
import coach.xfitness.xfit.model.ExerciseSummaryModel;
import coach.xfitness.xfit.model.assembler.ExerciseModelAssembler;
import coach.xfitness.xfit.model.assembler.ExerciseSummaryModelAssembler;
import coach.xfitness.xfit.repository.ExerciseRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/exercise")
@AllArgsConstructor
//@CrossOrigin(origins = "/*", methods = "GET")
@CrossOrigin("*") // FIXME
public class ExerciseController {
    private final ExerciseRepository repository;
    private final ExerciseModelAssembler modelAssembler;
    private final ExerciseSummaryModelAssembler summaryModelAssembler;
    private final PagedResourcesAssembler<Exercise> pagedResourcesAssembler;
    private final PagedResourcesAssembler<ExerciseRepository.ExerciseSummary> summaryPagedResourcesAssembler;

    @GetMapping(path = "{name}")
    public ResponseEntity<ExerciseModel> getExerciseByName(@PathVariable("name") String name) {
        return repository.findExerciseByName(name)
                .map(modelAssembler::toModel)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/summary")
    public ResponseEntity<PagedModel<ExerciseSummaryModel>> getExercisesSummary(Pageable pageable) {
        Page<ExerciseRepository.ExerciseSummary> exerciseSummaryPage = repository.getExercisesSummary(pageable);

        PagedModel<ExerciseSummaryModel> exerciseSummaryPagedModel = summaryPagedResourcesAssembler
                .toModel(exerciseSummaryPage, summaryModelAssembler);

        return ResponseEntity.ok(exerciseSummaryPagedModel);
    }

}
