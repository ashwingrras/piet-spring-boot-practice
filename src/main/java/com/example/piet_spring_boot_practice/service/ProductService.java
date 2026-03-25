package com.example.piet_spring_boot_practice.service;



import com.example.piet_spring_boot_practice.model.Product;

import java.util.List;

public interface ProductService {

    List<Product> fetchProductList();

    public Product createProduct(Product product);
}
