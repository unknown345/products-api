package com.products.api.products.web.response;

import static org.assertj.core.api.Assertions.assertThat;

import com.products.api.products.domain.Product;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class ProductResponseTest {

    @Test
    void mapsFromProduct() {
        Product product = new Product("P1");
        ReflectionTestUtils.setField(product, "id", 1L);

        ProductResponse response = ProductResponse.from(product);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("P1");
    }
}
