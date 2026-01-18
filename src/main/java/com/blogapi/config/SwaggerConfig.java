package com.blogapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Blog Management REST API")
                        .version("1.0.0")
                        .description("A comprehensive RESTful API for blog management built with Spring Boot 3.x. " +
                                "Provides CRUD operations for blog posts, categories, and comments with proper " +
                                "validation, error handling, and documentation.")
                        .contact(new Contact()
                                .name("Blog API Support")
                                .email("support@blogapi.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
