package coach.xfitness.xfit.model.assembler;

import coach.xfitness.xfit.controller.EquipmentController;
import coach.xfitness.xfit.domain.Equipment;
import coach.xfitness.xfit.model.EquipmentModel;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class EquipmentModelAssembler extends RepresentationModelAssemblerSupport<Equipment, EquipmentModel> {

    public EquipmentModelAssembler() {
        super(EquipmentController.class, EquipmentModel.class);
    }

    @NonNull
    @Override
    public EquipmentModel toModel(@NonNull Equipment entity) {
        EquipmentModel model = instantiateModel(entity);

        model.setId(entity.getId());
        model.setName(entity.getName());

        String name = entity.getName();

        model
                .add(linkTo(methodOn(EquipmentController.class)
                        .getEquipmentByName(name))
                        .withSelfRel())
                .add(linkTo(methodOn(EquipmentController.class)
                        .getAllEquipment(Pageable.unpaged()))
                        .withRel("all"));

        return model;
    }

    @NonNull
    @Override
    public CollectionModel<EquipmentModel> toCollectionModel(@NonNull Iterable<? extends Equipment> entities) {
        return super.toCollectionModel(entities)
                .add(linkTo(methodOn(EquipmentController.class)
                        .getAllEquipment(Pageable.unpaged()))
                        .withRel("all"));
    }

}