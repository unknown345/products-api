package com.products.api.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI productsApiOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Products API")
                        .description("API for listing and creating products.")
                        .version("v1")
                        .contact(new Contact().name("Products Team"))
                        .license(new License().name("Internal Licence")));
    }
}
