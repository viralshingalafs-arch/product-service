package com.example.product.controller;

import com.example.product.dto.ProductRequest;
import com.example.product.entity.Product;
import com.example.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        log.info("GET /api/products - Request received to fetch all products");
        List<Product> products = productService.getAllProducts();
        log.info("GET /api/products - Returning {} products", products.size());
        return ResponseEntity.ok(products);
    }

    @GetMapping("/getProductsByName")
    public ResponseEntity<List<Product>> getAllProductsByName(
            @RequestParam(value = "productName", required = false) String productName
    ) {
        log.info("GET /api/products - Request received to fetch products by productName");
            List<Product> products = productService.getAllProductsByName(productName);
        log.info("GET /api/products - Returning {} products", products.size());
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        log.info("GET /api/products/{} - Request received to fetch product", id);
        Product product = productService.getProductById(id);
        log.info("GET /api/products/{} - Product found: {}", id, product.getName());
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        log.info("POST /api/products - Request received to create product: {}", productRequest.getName());
        Product createdProduct = productService.createProduct(productRequest);
        log.info("POST /api/products - Product created successfully with ID: {}", createdProduct.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }
}
