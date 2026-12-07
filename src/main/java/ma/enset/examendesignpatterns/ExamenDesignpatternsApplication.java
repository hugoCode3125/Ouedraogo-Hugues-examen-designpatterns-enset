package ma.enset.examendesignpatterns;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExamenDesignpatternsApplication {


    public static void main(String[] args) {
        SpringApplication application =
                new SpringApplication(ExamenDesignpatternsApplication.class);

        application.setAdditionalProfiles("demo06");
        application.run(args);
    }

}
