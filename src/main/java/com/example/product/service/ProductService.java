package com.example.product.service;

import com.example.product.dto.ProductRequest;
import com.example.product.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    List<Product> getAllProductsByName(String productName);
    Product createProduct(ProductRequest productRequest);
    Product getProductById(Long id);
}
