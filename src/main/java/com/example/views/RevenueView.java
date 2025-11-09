package com.example.views;

import com.example.model.Revenue;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RevenueView {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void showRevenuesList(List<Revenue> revenues) {
        System.out.println("\n=== Lista de Receitas ===");
        revenues.forEach(this::showRevenue);
    }

    public void showRevenue(Revenue revenue) {
        System.out.println("\nDescrição: " + revenue.getDescription());
        System.out.printf("Valor: R$ %.2f%n", revenue.getAmount());
        System.out.println("Tipo: " + revenue.getType().getDescription());
        System.out.println("Categoria: " + revenue.getFrequencyType().getDescription());
        
        if (revenue.getType() == Revenue.RevenueType.MONTHLY) {
            System.out.println("Valor " + (revenue.isFixedAmount() ? "Fixo" : "Variável"));
            if (revenue.isFixedDate()) {
                System.out.println("Data: Todo dia " + revenue.getFixedDayOfMonth());
            } else {
                System.out.println("Data Prevista: " + revenue.getExpectedDate().format(DATE_FORMATTER));
            }
        } else {
            System.out.println("Data Prevista: " + revenue.getExpectedDate().format(DATE_FORMATTER));
        }
        System.out.println("----------------------------------------");
    }
}