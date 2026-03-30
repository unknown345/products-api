package com.products.api.products.web.response;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProductListResponseTest {

    @Test
    void wrapsProductsAndCount() {
        List<ProductResponse> products = List.of(
                new ProductResponse(1L, "P1"),
                new ProductResponse(2L, "P2")
        );

        ProductListResponse response = ProductListResponse.from(products);

        assertThat(response.products()).containsExactlyElementsOf(products);
        assertThat(response.count()).isEqualTo(2);
    }
}
