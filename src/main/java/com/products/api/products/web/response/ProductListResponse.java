package com.products.api.products.web.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record ProductListResponse(
        @Schema(description = "Products returned by the API")
        List<ProductResponse> products,
        @Schema(description = "Number of products returned", example = "2")
        int count
) {

    public static ProductListResponse from(List<ProductResponse> products) {
        return new ProductListResponse(products, products.size());
    }
}
