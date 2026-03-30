package com.products.api.products.service;

import com.products.api.products.domain.Product;
import com.products.api.products.repository.ProductRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<Product> getProducts() {
        List<Product> products = productRepository.findAllByOrderByIdAsc();
        log.info("Fetched products count={}", products.size());
        return products;
    }

    @Transactional
    public Product createProduct(String name) {
        String normalizedName = name.trim();
        log.info("Creating product name={}", normalizedName);
        Product savedProduct = productRepository.save(new Product(normalizedName));
        log.info("Created product id={}", savedProduct.getId());
        return savedProduct;
    }
}
