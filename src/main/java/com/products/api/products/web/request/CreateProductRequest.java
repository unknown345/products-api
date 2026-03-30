package com.products.api.products.web.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record CreateProductRequest(
        @Schema(description = "Product name", example = "P1")
        @NotBlank(message = "Product name is required.")
        String name
) {
}
