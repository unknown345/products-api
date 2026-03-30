package com.products.api.products.web.response;

import com.products.api.products.domain.Product;
import io.swagger.v3.oas.annotations.media.Schema;

public record ProductResponse(
        @Schema(description = "Generated product identifier", example = "1")
        Long id,
        @Schema(description = "Product name", example = "P1")
        String name
) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }
}
