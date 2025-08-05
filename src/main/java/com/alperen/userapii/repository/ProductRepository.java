package com.alperen.userapii.repository;

import com.alperen.userapii.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
