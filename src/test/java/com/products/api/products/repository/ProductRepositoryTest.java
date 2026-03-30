package com.products.api.products.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.products.api.products.domain.Product;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void findAllByOrderByIdAscReturnsProductsInAscendingIdOrder() {
        Product firstProduct = productRepository.save(new Product("P1"));
        Product secondProduct = productRepository.save(new Product("P2"));

        List<Product> products = productRepository.findAllByOrderByIdAsc();

        assertThat(products).extracting(Product::getId).containsExactly(firstProduct.getId(), secondProduct.getId());
        assertThat(products).extracting(Product::getName).containsExactly("P1", "P2");
    }
}
