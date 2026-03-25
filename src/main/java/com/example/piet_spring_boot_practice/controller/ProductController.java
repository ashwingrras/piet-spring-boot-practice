package com.example.piet_spring_boot_practice.controller;


import com.example.piet_spring_boot_practice.model.Product;
import com.example.piet_spring_boot_practice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public List<Product> fetchProductList()
    {
        return productService.fetchProductList();
    }

    @PostMapping("/create")
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);

    }
}

//http://localhost:8080/api/product/products
//http://localhost:8080/api/product/create