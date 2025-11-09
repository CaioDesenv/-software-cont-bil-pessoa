package com.example.controllers;

import com.example.model.Category;
import com.example.repositories.CategoryRepository;
import java.util.List;

public class CategoryController {
    private final CategoryRepository repository;

    public CategoryController() {
        this.repository = new CategoryRepository();
    }

    public void createCategory(Category category) {
        repository.save(category);
    }

    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    public void deleteCategory(Long id) {
        repository.delete(id);
    }
}