package com.alperen.userapii.controller;

import com.alperen.userapii.model.Category;
import com.alperen.userapii.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@Tag(name = "Category", description = "Kategori işlemleri")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Operation(summary = "Tüm kategorileri getir")
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @Operation(summary = "Yeni kategori oluştur")
    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return categoryService.createCategory(category);
    }

    @Operation(summary = "Kategori güncelle")
    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        return categoryService.createCategory(category); // aynı save metodu güncellemeyi de yapar
    }

    @Operation(summary = "Kategori sil")
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
    }

}
