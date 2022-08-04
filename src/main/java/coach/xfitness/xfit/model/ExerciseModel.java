package coach.xfitness.xfit.model;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.util.List;
import java.util.stream.Collectors;

@Relation(value = "exercise", collectionRelation = "exerciseCollection")
@JsonPropertyOrder({
        "id",
        "name", "title", "primer", "type",
        "primary", "secondary", "equipment",
        "steps", "tips", "references"
})
@Data @NoArgsConstructor @EqualsAndHashCode(callSuper = false)
public class ExerciseModel extends RepresentationModel<ExerciseModel> {
    private Long id;

    private String name;
    private String title;
    private String primer;
    private String type;

    @JsonProperty("primary") private List<MuscleModel> primaryMuscles;
    @JsonProperty("secondary") private List<MuscleModel> secondaryMuscles;
    private List<EquipmentModel> equipment;

    private List<String> steps;
    private List<String> tips;
    private List<String> references;

    public String toMultilineString() {
        return String.join("\n",
                "ExerciseModel(",
                "\t" + String.join(",\n\t",
                        "id=" + id,
                        "name=" + name,
                        "title=" + title,
                        "primer=" + primer,
                        "type=" + type,
                        primaryMuscles.stream()
                                .map(MuscleModel::toString)
                                .collect(Collectors.joining(
                                        ",\n\t\t",
                                        "primaryMuscles=[\n\t\t",
                                        "\n\t]"
                                )),
                        secondaryMuscles.stream()
                                .map(MuscleModel::toString)
                                .collect(Collectors.joining(
                                        ",\n\t\t",
                                        "secondaryMuscles=[\n\t\t",
                                        "\n\t]"
                                )),
                        equipment.stream()
                                .map(EquipmentModel::toString)
                                .collect(Collectors.joining(
                                        ",\n\t\t",
                                        "equipment=[\n\t\t",
                                        "\n\t]"
                                ))),
                ")");
    }
}
