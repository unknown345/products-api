package com.products.api.products.web.request;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class CreateProductRequestTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @AfterAll
    static void tearDownValidator() {
        validator = null;
    }

    @Test
    void acceptsNonBlankName() {
        CreateProductRequest request = new CreateProductRequest("P1");

        assertThat(validator.validate(request)).isEmpty();
    }

    @Test
    void rejectsBlankName() {
        CreateProductRequest request = new CreateProductRequest("   ");

        assertThat(validator.validate(request))
                .extracting(violation -> violation.getMessage())
                .containsExactly("Product name is required.");
    }
}
