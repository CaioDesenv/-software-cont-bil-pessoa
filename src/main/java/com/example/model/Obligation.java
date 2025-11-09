package com.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Obligation {
    private Long id;
    private String description;
    private BigDecimal totalAmount;
    private LocalDate firstDueDate;
    private Status status;
    private Category category;
    private Priority priority;
    private boolean isInstallment;
    private int numberOfInstallments;
    @JsonManagedReference
    private List<Installment> installments;

    public Obligation() {
        this.installments = new ArrayList<>();
        this.status = Status.PENDING;
        this.numberOfInstallments = 1;
    }

    public enum Status {
        PENDING,
        PAID,
        OVERDUE,
        CANCELLED
    }

    public enum Priority {
        LOW,
        MEDIUM,
        HIGH
    }

    public BigDecimal getInstallmentAmount() {
        if (numberOfInstallments <= 1) {
            return totalAmount;
        }
        return totalAmount.divide(BigDecimal.valueOf(numberOfInstallments));
    }
}