package com.products.api;

import static org.mockito.Mockito.mockStatic;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

class ProductsApiApplicationTest {

    @Test
    void mainInvokesSpringApplicationRun() {
        String[] args = {"--spring.main.banner-mode=off"};

        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            ProductsApiApplication.main(args);

            springApplication.verify(() -> SpringApplication.run(ProductsApiApplication.class, args));
        }
    }
}
