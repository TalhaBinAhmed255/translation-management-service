package com.digitaltolk.translationmanagementservice.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI translationOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Translation Management API")
                        .description("API documentation for Translation Management Service")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("DigitalTolk")
                                .email("support@digitaltolk.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }
}
