package com.example.product.config;

import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import com.github.javafaker.Faker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final Faker faker = new Faker();

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() > 0) {
            log.info("Products already exist in database. Skipping data initialization.");
            return;
        }

        log.info("Starting data initialization...");

        List<Product> products = new ArrayList<>();
        int numberOfProducts = 20;

        for (int i = 0; i < numberOfProducts; i++) {
            Product product = new Product();
            product.setName(generateProductName());
            products.add(product);
        }

        productRepository.saveAll(products);
        log.info("Successfully initialized {} products in the database.", products.size());
    }

    private String generateProductName() {
        return faker.options().option(
                faker.commerce().productName(),
                faker.commerce().productName() + " " + faker.commerce().material(),
                faker.app().name() + " Device",
                faker.company().name() + " " + faker.commerce().department());
    }
}
