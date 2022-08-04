package coach.xfitness.xfit.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

@Relation(value = "muscle", collectionRelation = "muscleCollection")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class MuscleModel extends RepresentationModel<MuscleModel> {
    private Long id;
    private String name;
}
