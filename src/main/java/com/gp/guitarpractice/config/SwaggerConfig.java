package com.gp.guitarpractice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI guitarPracticeOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Guitar Gear & Setup Manager API")
                        .description("RESTful API for managing guitars, gear, setups, and musical styles")
                        .version("v1.0"));
    }
}

