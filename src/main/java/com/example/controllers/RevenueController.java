package com.example.controllers;

import com.example.model.Revenue;
import com.example.repositories.RevenueRepository;
import java.util.List;
import java.util.Optional;

public class RevenueController {
    private final RevenueRepository repository;

    public RevenueController() {
        this.repository = new RevenueRepository();
    }

    // Constructor for tests or external injection
    public RevenueController(RevenueRepository repository) {
        this.repository = repository;
    }

    public Revenue createRevenue(Revenue revenue) {
        repository.save(revenue);
        return revenue;
    }

    public List<Revenue> getAllRevenues() {
        return repository.findAll();
    }

    public Optional<Revenue> getRevenueById(String id) {
        return repository.findAll().stream()
                .filter(r -> r.getId().equals(id))
                .findFirst();
    }

    public List<Revenue> getRevenuesByType(Revenue.RevenueType type) {
        return repository.findAll().stream()
                .filter(r -> r.getType() == type)
                .toList();
    }

    public void deleteRevenue(String id) {
        repository.delete(id);
    }
}