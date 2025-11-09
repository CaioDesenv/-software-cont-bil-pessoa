package com.example.controllers;

import com.example.model.Obligation;
import com.example.repositories.ObligationRepository;
import java.util.List;

public class ObligationController {
    private final ObligationRepository repository;

    public ObligationController() {
        this.repository = new ObligationRepository();
    }

    public void createObligation(Obligation obligation) {
        repository.save(obligation);
    }

    public List<Obligation> getAllObligations() {
        return repository.findAll();
    }

    public void deleteObligation(Long id) {
        repository.delete(id);
    }

    public void markAsPaid(Long id) {
        repository.findAll().stream()
            .filter(o -> o.getId().equals(id))
            .findFirst()
            .ifPresent(obligation -> {
                obligation.setStatus(Obligation.Status.PAID);
                repository.save(obligation);
            });
    }
}