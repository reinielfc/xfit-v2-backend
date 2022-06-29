package coach.xfitness.xfit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties
public class XfitApplication {

    public static void main(String[] args) {
        SpringApplication.run(XfitApplication.class, args);
    }

}
