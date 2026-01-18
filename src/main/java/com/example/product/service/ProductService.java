package com.example.product.service;

import com.example.product.dto.ProductRequest;
import com.example.product.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product createProduct(ProductRequest productRequest);
    Product getProductById(Long id);
}
