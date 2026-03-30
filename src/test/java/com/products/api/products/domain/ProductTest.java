package com.products.api.products.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class ProductTest {

    @Test
    void storesIdAndName() {
        Product product = new Product("P1");
        ReflectionTestUtils.setField(product, "id", 1L);

        assertThat(product.getId()).isEqualTo(1L);
        assertThat(product.getName()).isEqualTo("P1");
    }
}
