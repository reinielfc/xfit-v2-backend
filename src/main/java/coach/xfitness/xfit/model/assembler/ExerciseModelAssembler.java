package coach.xfitness.xfit.model.assembler;

import coach.xfitness.xfit.controller.ExerciseController;
import coach.xfitness.xfit.domain.Exercise;
import coach.xfitness.xfit.model.ExerciseModel;
import coach.xfitness.xfit.model.mapper.ExerciseModelMapper;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class ExerciseModelAssembler extends RepresentationModelAssemblerSupport<Exercise, ExerciseModel> {

    private final ExerciseModelMapper modelMapper;

    public ExerciseModelAssembler(
            ExerciseModelMapper modelMapper) {
        super(ExerciseController.class, ExerciseModel.class);
        this.modelMapper = modelMapper;
    }

    @NonNull
    @Override
    public ExerciseModel toModel(@NonNull Exercise entity) {
        ExerciseModel model = instantiateModel(entity);

        model.add(linkTo(methodOn(ExerciseController.class)
                .getExerciseByName(entity.getName()))
                .withSelfRel());

        return modelMapper.map(entity, model);
    }

    @NonNull
    @Override
    public CollectionModel<ExerciseModel> toCollectionModel(@NonNull Iterable<? extends Exercise> entities) {
        return super.toCollectionModel(entities);
    }
}
