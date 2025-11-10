package com.example.student.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI studentAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("🎓 Student Management API")
                        .description("REST API for managing students - built with Spring Boot 3")
                        .version("1.0.0"));
    }
}
