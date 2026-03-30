package com.products.api.products.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.products.api.products.domain.Product;
import com.products.api.products.repository.ProductRepository;
import java.lang.reflect.Field;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void getProductsReturnsProductsOrderedById() throws Exception {
        Product firstProduct = createProduct(1L, "P1");
        Product secondProduct = createProduct(2L, "P2");

        when(productRepository.findAllByOrderByIdAsc()).thenReturn(List.of(firstProduct, secondProduct));

        List<Product> products = productService.getProducts();

        assertThat(products).containsExactly(firstProduct, secondProduct);
    }

    @Test
    void createProductTrimsNameBeforeSaving() {
        when(productRepository.save(org.mockito.ArgumentMatchers.any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        productService.createProduct("  P1  ");

        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        verify(productRepository).save(productCaptor.capture());
        assertThat(productCaptor.getValue().getName()).isEqualTo("P1");
    }

    private Product createProduct(Long id, String name) throws Exception {
        Product product = new Product(name);
        Field idField = Product.class.getDeclaredField("id");
        idField.setAccessible(true);
        idField.set(product, id);
        return product;
    }
}
