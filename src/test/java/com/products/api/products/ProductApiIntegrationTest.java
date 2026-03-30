package com.products.api.products;

import static org.assertj.core.api.Assertions.assertThat;

import com.products.api.products.repository.ProductRepository;
import com.products.api.products.web.response.ProductListResponse;
import com.products.api.products.web.response.ProductResponse;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class ProductApiIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
    }

    @Test
    void createThenListProductsWorksEndToEnd() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, String>> request = new HttpEntity<>(Map.of("name", "P1"), headers);

        ResponseEntity<ProductResponse> createResponse = restTemplate.postForEntity(
                baseUrl("/api/v1/products"),
                request,
                ProductResponse.class
        );

        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(createResponse.getBody()).isNotNull();
        assertThat(createResponse.getBody().id()).isNotNull();
        assertThat(createResponse.getBody().name()).isEqualTo("P1");
        assertThat(createResponse.getHeaders().getLocation())
                .hasToString("/api/v1/products/" + createResponse.getBody().id());
        assertThat(createResponse.getHeaders().getFirst("X-Correlation-Id")).isNotBlank();

        ResponseEntity<ProductListResponse> listResponse = restTemplate.getForEntity(
                baseUrl("/api/v1/products"),
                ProductListResponse.class
        );

        assertThat(listResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(listResponse.getHeaders().getFirst("X-Correlation-Id")).isNotBlank();
        assertThat(listResponse.getBody()).isNotNull();
        assertThat(listResponse.getBody().count()).isEqualTo(1);
        List<ProductResponse> products = listResponse.getBody().products();
        assertThat(products).hasSize(1);
        assertThat(products.get(0).name()).isEqualTo("P1");
    }

    private String baseUrl(String path) {
        return "http://localhost:" + port + path;
    }
}
