package coach.xfitness.xfit.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

@Relation(value = "equipment", collectionRelation = "equipmentCollection")
@Data @NoArgsConstructor @EqualsAndHashCode(callSuper = false)
public class EquipmentModel extends RepresentationModel<EquipmentModel> {
    private Long id;
    private String name;
}
