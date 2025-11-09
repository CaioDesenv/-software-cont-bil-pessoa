package com.example.repositories;

import com.example.model.Revenue;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.Data;

public class RevenueRepository extends JsonRepository<RevenueRepository.RevenueData> {
    private List<Revenue> revenues;
    
    public RevenueRepository() {
        super("revenues.json", RevenueData.class);
        loadData();
    }
    
    private void loadData() {
        RevenueData data = loadFromFile();
        if (data == null) {
            revenues = new ArrayList<>();
        } else {
            revenues = data.getRevenues();
        }
    }
    
    public void save() {
        RevenueData data = new RevenueData();
        data.setRevenues(revenues);
        saveToFile(data);
    }
    
    public List<Revenue> findAll() {
        return new ArrayList<>(revenues);
    }
    
    public void save(Revenue revenue) {
        if (revenue.getId() == null) {
            revenue.setId(generateId());
        }
        revenues.removeIf(r -> r.getId().equals(revenue.getId()));
        revenues.add(revenue);
        save();
    }

    public void delete(String id) {
        revenues.removeIf(r -> r.getId().equals(id));
        save();
    }
    
    private String generateId() {
        return UUID.randomUUID().toString();
    }
    
    @Data
    public static class RevenueData {
        private List<Revenue> revenues = new ArrayList<>();
    }
}