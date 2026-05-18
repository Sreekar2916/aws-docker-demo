package com.example.awsapp.controller;

import com.example.awsapp.entity.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class ProductController {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public ProductController() {
        products.add(new Product(counter.incrementAndGet(), "Laptop", 1200.00));
        products.add(new Product(counter.incrementAndGet(), "Phone", 800.00));
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot AWS Docker Demo!";
    }

    @GetMapping("/health")
    public String health() {
        return "Spring Boot app is running on AWS EC2 using Docker!";
    }

    @GetMapping("/products")
    public List<Product> getProducts() {
        return products;
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        product.setId(counter.incrementAndGet());
        products.add(product);
        return product;
    }
}