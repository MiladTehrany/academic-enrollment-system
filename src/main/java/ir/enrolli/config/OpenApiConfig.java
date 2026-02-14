package ir.enrolli.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Create by: Milad Tehrany
 * Date: 2/13/2026
 * Time: 8:20 PM
 */

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Enrolli")
                        .version("v1")
                        .description("Academic Enrollment System"));

    }
}
