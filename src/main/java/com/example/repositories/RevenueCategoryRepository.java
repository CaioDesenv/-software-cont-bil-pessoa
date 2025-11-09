package com.example.repositories;

import com.example.model.RevenueCategory;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

public class RevenueCategoryRepository extends JsonRepository<RevenueCategoryRepository.RevenueCategoryData> {
    private List<RevenueCategory> categories;
    
    public RevenueCategoryRepository() {
        super("revenue_categories.json", RevenueCategoryData.class);
        loadData();
    }
    
    private void loadData() {
        RevenueCategoryData data = loadFromFile();
        if (data == null) {
            categories = new ArrayList<>();
        } else {
            categories = data.getCategories();
        }
    }
    
    public void save() {
        RevenueCategoryData data = new RevenueCategoryData();
        data.setCategories(categories);
        saveToFile(data);
    }
    
    public List<RevenueCategory> findAll() {
        return new ArrayList<>(categories);
    }
    
    public void save(RevenueCategory category) {
        if (category.getId() == null) {
            category.setId(generateId());
        }
        categories.removeIf(c -> c.getId().equals(category.getId()));
        categories.add(category);
        save();
    }
    
    private Long generateId() {
        return categories.stream()
                .mapToLong(RevenueCategory::getId)
                .max()
                .orElse(0) + 1;
    }
    
    @Data
    public static class RevenueCategoryData {
        private List<RevenueCategory> categories = new ArrayList<>();
    }
}