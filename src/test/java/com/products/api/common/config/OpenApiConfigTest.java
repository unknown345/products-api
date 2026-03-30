package com.products.api.common.config;

import static org.assertj.core.api.Assertions.assertThat;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

class OpenApiConfigTest {

    @Test
    void createsOpenApiMetadata() {
        OpenAPI openAPI = new OpenApiConfig().productsApiOpenApi();

        assertThat(openAPI.getInfo().getTitle()).isEqualTo("Products API");
        assertThat(openAPI.getInfo().getDescription()).isEqualTo("API for listing and creating products.");
        assertThat(openAPI.getInfo().getVersion()).isEqualTo("v1");
        assertThat(openAPI.getInfo().getContact().getName()).isEqualTo("Products Team");
        assertThat(openAPI.getInfo().getLicense().getName()).isEqualTo("Internal Licence");
    }
}
