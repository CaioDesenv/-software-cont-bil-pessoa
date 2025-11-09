package com.example.repositories;

import com.example.model.Category;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

public class CategoryRepository extends JsonRepository<CategoryRepository.CategoryData> {
    private List<Category> categories;
    
    public CategoryRepository() {
        super("categories.json", CategoryData.class);
        loadData();
    }
    
    private void loadData() {
        CategoryData data = loadFromFile();
        if (data == null) {
            categories = new ArrayList<>();
        } else {
            categories = data.getCategories();
        }
    }
    
    public void save() {
        CategoryData data = new CategoryData();
        data.setCategories(categories);
        saveToFile(data);
    }
    
    public List<Category> findAll() {
        return new ArrayList<>(categories);
    }
    
    public void save(Category category) {
        if (category.getId() == null) {
            category.setId(generateId());
        }
        categories.removeIf(c -> c.getId().equals(category.getId()));
        categories.add(category);
        save();
    }
    
    public void delete(Long id) {
        categories.removeIf(c -> c.getId().equals(id));
        save();
    }
    
    private Long generateId() {
        return categories.stream()
                .mapToLong(Category::getId)
                .max()
                .orElse(0) + 1;
    }
    
    @Data
    public static class CategoryData {
        private List<Category> categories = new ArrayList<>();
    }
}