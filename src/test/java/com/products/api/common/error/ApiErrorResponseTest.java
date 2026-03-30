package com.products.api.common.error;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class ApiErrorResponseTest {

    @Test
    void exposesErrorResponseFields() {
        Instant timestamp = Instant.parse("2026-03-30T00:00:00Z");
        ApiErrorResponse response = new ApiErrorResponse(
                timestamp,
                400,
                "Bad Request",
                "VALIDATION_ERROR",
                "Product name is required.",
                "/api/v1/products"
        );

        assertThat(response.timestamp()).isEqualTo(timestamp);
        assertThat(response.status()).isEqualTo(400);
        assertThat(response.error()).isEqualTo("Bad Request");
        assertThat(response.code()).isEqualTo("VALIDATION_ERROR");
        assertThat(response.message()).isEqualTo("Product name is required.");
        assertThat(response.path()).isEqualTo("/api/v1/products");
    }
}
