package com.example.piet_spring_boot_practice.repository;


import com.example.piet_spring_boot_practice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
