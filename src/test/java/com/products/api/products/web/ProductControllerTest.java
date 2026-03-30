package com.products.api.products.web;

import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.products.api.common.error.ApiException;
import com.products.api.common.config.CorsProperties;
import com.products.api.common.config.WebConfig;
import com.products.api.common.error.GlobalExceptionHandler;
import com.products.api.products.domain.Product;
import com.products.api.products.service.ProductService;
import java.lang.reflect.Field;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@WebMvcTest(ProductController.class)
@Import({GlobalExceptionHandler.class, WebConfig.class, ProductControllerTest.TestConfig.class})
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    void getProductsReturnsProducts() throws Exception {
        when(productService.getProducts()).thenReturn(List.of(
                createProduct(1L, "P1"),
                createProduct(2L, "P2")
        ));

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(2))
                .andExpect(jsonPath("$.products[0].id").value(1))
                .andExpect(jsonPath("$.products[0].name").value("P1"))
                .andExpect(jsonPath("$.products[1].id").value(2))
                .andExpect(jsonPath("$.products[1].name").value("P2"));
    }

    @Test
    void createProductReturnsCreatedProduct() throws Exception {
        when(productService.createProduct("P1"))
                .thenReturn(createProduct(1L, "P1"));

        mockMvc.perform(post("/api/v1/products")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "P1"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/products/1"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("P1"));
    }

    @Test
    void createProductRejectsBlankName() throws Exception {
        mockMvc.perform(post("/api/v1/products")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "   "
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.message").value("Product name is required."))
                .andExpect(jsonPath("$.path").value("/api/v1/products"));
    }

    @Test
    void createProductReturnsConflictWhenDatabaseConstraintFails() throws Exception {
        when(productService.createProduct("P1"))
                .thenThrow(new DataIntegrityViolationException("duplicate key"));

        mockMvc.perform(post("/api/v1/products")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "P1"
                                }
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.error").value("Conflict"))
                .andExpect(jsonPath("$.code").value("DATA_INTEGRITY_VIOLATION"))
                .andExpect(jsonPath("$.message").value(
                        "The request could not be completed because it violates a database constraint."
                ))
                .andExpect(jsonPath("$.path").value("/api/v1/products"));
    }

    @Test
    void createProductReturnsServiceUnavailableWhenDatabaseIsDown() throws Exception {
        when(productService.createProduct("P1"))
                .thenThrow(new DataAccessResourceFailureException("connection refused"));

        mockMvc.perform(post("/api/v1/products")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "P1"
                                }
                                """))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value(503))
                .andExpect(jsonPath("$.error").value("Service Unavailable"))
                .andExpect(jsonPath("$.code").value("DATABASE_UNAVAILABLE"))
                .andExpect(jsonPath("$.message").value("The database is currently unavailable."))
                .andExpect(jsonPath("$.path").value("/api/v1/products"));
    }

    @Test
    void createProductReturnsProblemDetailWhenServiceValidationFails() throws Exception {
        when(productService.createProduct("P1"))
                .thenThrow(new ApiException(HttpStatus.BAD_REQUEST, "PRODUCT_NAME_REQUIRED", "Product name is required."));

        mockMvc.perform(post("/api/v1/products")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "P1"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.code").value("PRODUCT_NAME_REQUIRED"))
                .andExpect(jsonPath("$.message").value("Product name is required."))
                .andExpect(jsonPath("$.path").value("/api/v1/products"));
    }

    private Product createProduct(Long id, String name) throws Exception {
        Product product = new Product(name);
        Field idField = Product.class.getDeclaredField("id");
        idField.setAccessible(true);
        idField.set(product, id);
        return product;
    }

    @TestConfiguration
    static class TestConfig {

        @Bean
        CorsProperties corsProperties() {
            return new CorsProperties(java.util.List.of("http://localhost:5173"));
        }
    }
}
