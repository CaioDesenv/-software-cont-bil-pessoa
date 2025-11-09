package com.example.legacy;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class Revenue {
    private String id;
    private String description;
    private BigDecimal amount;
    private com.example.model.Revenue.RevenueType type;
    private com.example.model.Revenue.FrequencyType frequencyType;
    private boolean fixedAmount;
    private boolean fixedDate;
    private Integer fixedDayOfMonth;
    private LocalDate expectedDate;
}
