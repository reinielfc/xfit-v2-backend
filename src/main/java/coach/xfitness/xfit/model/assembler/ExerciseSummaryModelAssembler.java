package coach.xfitness.xfit.model.assembler;

import coach.xfitness.xfit.controller.ExerciseController;
import coach.xfitness.xfit.model.ExerciseSummaryModel;
import coach.xfitness.xfit.model.mapper.ExerciseModelMapper;
import coach.xfitness.xfit.repository.ExerciseRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class ExerciseSummaryModelAssembler extends RepresentationModelAssemblerSupport<ExerciseRepository.ExerciseSummary, ExerciseSummaryModel> {

    private final ExerciseModelMapper modelMapper;

    public ExerciseSummaryModelAssembler(ExerciseModelMapper modelMapper) {
        super(ExerciseController.class, ExerciseSummaryModel.class);
        this.modelMapper = modelMapper;
    }

    @NonNull
    @Override
    public ExerciseSummaryModel toModel(@NonNull ExerciseRepository.ExerciseSummary entity) {
        ExerciseSummaryModel model = instantiateModel(entity);

        model.add(linkTo(methodOn(ExerciseController.class)
                .getExerciseByName(entity.getName()))
                .withRel("details"));

        return modelMapper.map(entity, model);
    }

    @NonNull
    @Override
    public CollectionModel<ExerciseSummaryModel> toCollectionModel(
            @NonNull Iterable<? extends ExerciseRepository.ExerciseSummary> entities) {
        return super.toCollectionModel(entities)
                .add(linkTo(methodOn(ExerciseController.class)
                        .getExercisesSummary(Pageable.unpaged()))
                        .withRel("all"));
    }
}
