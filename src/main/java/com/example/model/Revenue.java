package com.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Revenue {
    private String id;
    private String description;
    private BigDecimal amount;
    private RevenueType type;
    private FrequencyType frequencyType;
    private boolean fixedAmount;
    private boolean fixedDate;
    private Integer fixedDayOfMonth;
    private LocalDate expectedDate;

    public enum RevenueType {
        MONTHLY("Mensal"),
        ANNUAL("Anual"),
        SPORADIC("Esporádica");

        private final String description;

        RevenueType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    public enum FrequencyType {
        SALARY("Salário"),
        BENEFIT("Benefício"),
        INVESTMENT("Investimento"),
        RENTAL("Aluguel"),
        OTHER("Outros");

        private final String description;

        FrequencyType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
