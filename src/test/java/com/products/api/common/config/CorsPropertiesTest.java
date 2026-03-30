package com.products.api.common.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class CorsPropertiesTest {

    @Test
    void exposesAllowedOrigins() {
        CorsProperties properties = new CorsProperties(List.of("http://localhost:5173", "http://localhost:3000"));

        assertThat(properties.allowedOrigins()).containsExactly("http://localhost:5173", "http://localhost:3000");
    }
}
