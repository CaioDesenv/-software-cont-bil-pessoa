package com.example.controller;

import com.example.model.Obligation;
import com.example.model.Installment;
import com.example.repositories.ObligationRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ObligationController {
    private final ObligationRepository repository;
    private long nextInstallmentId;

    public ObligationController() {
        this.repository = new ObligationRepository();
        this.nextInstallmentId = calculateMaxInstallmentId();
    }

    private long calculateMaxInstallmentId() {
        return repository.findAll().stream()
                .flatMap(o -> o.getInstallments().stream())
                .mapToLong(Installment::getId)
                .max()
                .orElse(0) + 1;
    }

    public Obligation createObligation(Obligation obligation) {
        repository.save(obligation);
        
        if (obligation.isInstallment() && obligation.getNumberOfInstallments() > 1) {
            createInstallments(obligation);
        } else {
            Installment singleInstallment = createSingleInstallment(obligation);
            obligation.getInstallments().add(singleInstallment);
        }
        
        repository.save(obligation);
        return obligation;
    }

    private void createInstallments(Obligation obligation) {
        LocalDate dueDate = obligation.getFirstDueDate();
        for (int i = 1; i <= obligation.getNumberOfInstallments(); i++) {
            Installment installment = new Installment();
            installment.setId(nextInstallmentId++);
            installment.setObligation(obligation);
            installment.setInstallmentNumber(i);
            installment.setTotalInstallments(obligation.getNumberOfInstallments());
            installment.setAmount(obligation.getInstallmentAmount());
            installment.setDueDate(dueDate);
            installment.setStatus(Installment.Status.PENDING);
            
            obligation.getInstallments().add(installment);
            dueDate = dueDate.plusMonths(1); // Próximo vencimento
        }
    }

    private Installment createSingleInstallment(Obligation obligation) {
        Installment installment = new Installment();
        installment.setId(nextInstallmentId++);
        installment.setObligation(obligation);
        installment.setInstallmentNumber(1);
        installment.setTotalInstallments(1);
        installment.setAmount(obligation.getTotalAmount());
        installment.setDueDate(obligation.getFirstDueDate());
        installment.setStatus(Installment.Status.PENDING);
        return installment;
    }

    public List<Obligation> getAllObligations() {
        return repository.findAll();
    }

    public Optional<Obligation> getObligationById(Long id) {
        return repository.findAll().stream()
                .filter(o -> o.getId().equals(id))
                .findFirst();
    }

    public void updateInstallmentStatus(Long obligationId, Long installmentId, Installment.Status status) {
        getObligationById(obligationId).ifPresent(obligation -> {
            obligation.getInstallments().stream()
                    .filter(i -> i.getId().equals(installmentId))
                    .findFirst()
                    .ifPresent(i -> i.setStatus(status));
            
            updateObligationStatus(obligation);
            repository.save(obligation);
        });
    }

    private void updateObligationStatus(Obligation obligation) {
        boolean allPaid = obligation.getInstallments().stream()
                .allMatch(i -> i.getStatus() == Installment.Status.PAID);
        boolean hasOverdue = obligation.getInstallments().stream()
                .anyMatch(i -> i.getStatus() == Installment.Status.OVERDUE);
        
        if (allPaid) {
            obligation.setStatus(Obligation.Status.PAID);
        } else if (hasOverdue) {
            obligation.setStatus(Obligation.Status.OVERDUE);
        } else {
            obligation.setStatus(Obligation.Status.PENDING);
        }
    }

    public List<Obligation> getOverdueObligations() {
        return repository.findAll().stream()
                .filter(o -> o.getStatus() == Obligation.Status.OVERDUE)
                .toList();
    }

    public boolean deleteObligation(Long id) {
        repository.delete(id);
        return true;
    }

    public java.util.Optional<Obligation> updateObligation(Obligation obligation) {
        if (obligation.getId() == null) {
            return java.util.Optional.empty();
        }

        // normalize installments when changing installment settings
        if (obligation.isInstallment()) {
            // rebuild installments according to numberOfInstallments
            obligation.getInstallments().clear();
            if (obligation.getNumberOfInstallments() > 1) {
                createInstallments(obligation);
            } else {
                obligation.getInstallments().add(createSingleInstallment(obligation));
            }
        } else {
            // not installment: keep a single installment representing full amount
            obligation.getInstallments().clear();
            obligation.getInstallments().add(createSingleInstallment(obligation));
        }

        updateObligationStatus(obligation);
        repository.save(obligation);
        return java.util.Optional.of(obligation);
    }
}