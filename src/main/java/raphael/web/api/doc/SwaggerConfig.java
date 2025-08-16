package raphael.web.api.doc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.models.GroupedOpenApi;


@Configuration
public class SwaggerConfig {
    @Bean
    public GroupedOpenApi detailApi(){
        return GroupedOpenApi.builder().group("public").packagesToScan("raphael.web.api.controller").build();
    }
}
