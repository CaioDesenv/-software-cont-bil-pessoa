package com.example.controller;

import com.example.model.Category;
import com.example.repositories.CategoryRepository;
import java.util.List;
import java.util.Optional;

public class CategoryController {
    private final CategoryRepository repository;

    public CategoryController() {
        this.repository = new CategoryRepository();
    }

    public Category createCategory(Category category) {
        repository.save(category);
        return category;
    }

    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    public Optional<Category> getCategoryById(Long id) {
        return repository.findAll().stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public boolean deleteCategory(Long id) {
        repository.delete(id);
        return true;
    }

    public Optional<Category> updateCategory(Category category) {
        if (category.getId() == null) {
            return Optional.empty();
        }
        repository.save(category);
        return Optional.of(category);
    }
}