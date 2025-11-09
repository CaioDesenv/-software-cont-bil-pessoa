package com.example.legacy;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class Obligation {
    private String id;
    private String description;
    private com.example.model.Category category;
    private BigDecimal amount;
    private LocalDate dueDate;
    private boolean isPaid;
    private int totalInstallments;
    private int currentInstallment;
}
