package com.example.product.service;

import com.example.product.dto.ProductRequest;
import com.example.product.entity.Product;
import com.example.product.exception.BadRequestException;
import com.example.product.exception.ProductNotFoundException;
import com.example.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        log.info("Fetching all products");
        try {
            List<Product> products = productRepository.findAll();
            log.info("Successfully fetched {} products", products.size());
            return products;
        } catch (Exception e) {
            log.error("Error fetching products: ", e);
            throw new RuntimeException("Failed to fetch products", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getAllProductsByName(String productName) {
        log.info("Fetching all products");
        try {
            List<Product> products = productRepository.findByNameContainingIgnoreCase(productName);
            log.info("Successfully fetched {} products", products.size());
            return products;
        } catch (Exception e) {
            log.error("Error fetching products: ", e);
            throw new RuntimeException("Failed to fetch products", e);
        }
    }

    @Override
    public Product createProduct(ProductRequest productRequest) {
        log.info("Creating new product with name: {}", productRequest.getName());
        try {
            if (productRequest.getName() == null || productRequest.getName().trim().isEmpty()) {
                log.warn("Attempted to create product with empty name");
                throw new BadRequestException("Product name cannot be empty");
            }

            Product product = new Product();
            product.setName(productRequest.getName().trim());

            Product savedProduct = productRepository.save(product);
            log.info("Successfully created product with ID: {}", savedProduct.getId());
            return savedProduct;
        } catch (BadRequestException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error creating product: ", e);
            throw new RuntimeException("Failed to create product", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Product getProductById(Long id) {
        log.info("Fetching product with ID: {}", id);
        return productRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Product not found with ID: {}", id);
                    return new ProductNotFoundException("Product not found with ID: " + id);
                });
    }
}
