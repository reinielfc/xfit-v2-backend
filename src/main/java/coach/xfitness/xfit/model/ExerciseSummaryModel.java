package coach.xfitness.xfit.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.util.List;

@Relation(value = "exerciseSummary", collectionRelation = "exerciseSummaryCollection")
@JsonPropertyOrder({
        "id",
        "name", "title", "primer", "type",
        "primary", "secondary", "equipment"
})
@Data @NoArgsConstructor @EqualsAndHashCode(callSuper = false)
public class ExerciseSummaryModel extends RepresentationModel<ExerciseSummaryModel> {
    private Long id;

    private String name;
    private String title;
    private String primer;
    private String type;

    @JsonProperty("primary") private List<String> primaryMuscles;
    @JsonProperty("secondary") private List<String> secondaryMuscles;
    private List<String> equipment;

    public String toMultilineString() {
        return String.join("\n",
                "ExerciseSummaryModel(",
                "\t" + String.join(",\n\t",
                        "id=" + id,
                        "name=" + name,
                        "title=" + title,
                        "primer=" + primer,
                        "type=" + type,
                        "primaryMuscles=" + primaryMuscles,
                        "secondaryMuscles=" + secondaryMuscles,
                        "equipment=" + equipment),
                ")");
    }
}
