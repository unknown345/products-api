package com.products.api.common.error;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class ApiExceptionTest {

    @Test
    void exposesStatusCodeAndMessage() {
        ApiException exception = new ApiException(HttpStatus.BAD_REQUEST, "PRODUCT_NAME_REQUIRED", "Product name is required.");

        assertThat(exception.getStatus()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(exception.getCode()).isEqualTo("PRODUCT_NAME_REQUIRED");
        assertThat(exception.getMessage()).isEqualTo("Product name is required.");
    }
}
