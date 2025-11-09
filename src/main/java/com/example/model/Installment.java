package com.example.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Installment {
    private Long id;
    @JsonBackReference
    private Obligation obligation;
    private int installmentNumber;
    private int totalInstallments;
    private BigDecimal amount;
    private LocalDate dueDate;
    private Status status;

    public enum Status {
        PENDING,
        PAID,
        OVERDUE,
        CANCELLED
    }
}