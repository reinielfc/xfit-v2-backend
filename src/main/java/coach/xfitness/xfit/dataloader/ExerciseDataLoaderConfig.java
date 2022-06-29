package coach.xfitness.xfit.dataloader;

import lombok.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "application.dataloader")
@Getter @Setter
public class ExerciseDataLoaderConfig {
    private Boolean loadData;
    private String jsonDataPath;
}
