package coach.xfitness.xfit.dataloader;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode
@JsonIgnoreProperties({"svg", "png"})
public class ExerciseDto {
    @JsonIgnore
    private Long id;

    private String name;

    private String title;
    private String primer;
    private String type;

    @JsonProperty("primary")
    private List<String> primaryMuscles;

    @JsonProperty("secondary")
    private List<String> secondaryMuscles;

    private List<String> equipment;

    private List<String> steps;
    private List<String> tips;
    private List<String> references;
}
