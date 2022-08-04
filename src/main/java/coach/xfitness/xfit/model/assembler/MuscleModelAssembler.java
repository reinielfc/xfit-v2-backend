package coach.xfitness.xfit.model.assembler;

import coach.xfitness.xfit.controller.MuscleController;
import coach.xfitness.xfit.domain.Muscle;
import coach.xfitness.xfit.model.MuscleModel;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class MuscleModelAssembler extends RepresentationModelAssemblerSupport<Muscle, MuscleModel> {

    public MuscleModelAssembler() {
        super(MuscleController.class, MuscleModel.class);
    }

    @NonNull
    @Override
    public MuscleModel toModel(@NonNull Muscle entity) {
        MuscleModel model = instantiateModel(entity);

        model.setId(entity.getId());
        model.setName(entity.getName());

        String name = entity.getName();

        model
                .add(linkTo(methodOn(MuscleController.class)
                        .getMuscleByName(name))
                        .withSelfRel())
                .add(linkTo(methodOn(MuscleController.class)
                        .getAllMuscles(Pageable.unpaged()))
                        .withRel("all"));

        return model;
    }

    @NonNull
    @Override
    public CollectionModel<MuscleModel> toCollectionModel(@NonNull Iterable<? extends Muscle> entities) {
        return super.toCollectionModel(entities)
                .add(linkTo(methodOn(MuscleController.class)
                        .getAllMuscles(Pageable.unpaged()))
                        .withRel("all"));
    }
}
