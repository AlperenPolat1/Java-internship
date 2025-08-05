package com.alperen.userapii.repository;

import com.alperen.userapii.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
