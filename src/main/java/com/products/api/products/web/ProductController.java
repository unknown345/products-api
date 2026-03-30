package com.products.api.products.web;

import com.products.api.common.error.ApiErrorResponse;
import com.products.api.products.domain.Product;
import com.products.api.products.service.ProductService;
import com.products.api.products.web.request.CreateProductRequest;
import com.products.api.products.web.response.ProductListResponse;
import com.products.api.products.web.response.ProductResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Tag(name = "Products", description = "Endpoints for listing and creating products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    @Operation(summary = "List products", description = "Returns all products ordered by id.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Products returned successfully",
                    content = @Content(schema = @Schema(implementation = ProductListResponse.class))
            ),
            @ApiResponse(
                    responseCode = "503",
                    description = "Database unavailable",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ProductListResponse getProducts() {
        log.info("Received request to list products");
        List<ProductResponse> responses = productService.getProducts()
                .stream()
                .map(ProductResponse::from)
                .toList();
        log.info("Returning products count={}", responses.size());
        return ProductListResponse.from(responses);
    }

    @PostMapping
    @Operation(summary = "Create product", description = "Creates a product with a required name.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Product created successfully",
                    content = @Content(schema = @Schema(implementation = ProductResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Request validation failed",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Database constraint violation",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "503",
                    description = "Database unavailable",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest request) {
        log.info("Received request to create product");
        Product product = productService.createProduct(request.name());
        ProductResponse response = ProductResponse.from(product);
        log.info("Returning created product id={}", response.id());

        return ResponseEntity.created(URI.create("/api/v1/products/" + response.id()))
                .body(response);
    }
}
