package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.model.Revenue;
import com.example.repositories.RevenueRepository;
import com.example.controllers.RevenueController;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RevenueTest {
    private RevenueController controller;
    private RevenueRepository repository;

    @BeforeEach
    void setUp() {
        repository = new RevenueRepository();
        controller = new RevenueController(repository);
    }

    @Test
    void shouldCreateAndRetrieveRevenue() {
        // Arrange
        Revenue revenue = new Revenue();
        revenue.setDescription("Salário Mensal");
        revenue.setAmount(new BigDecimal("5000.00"));
        revenue.setType(Revenue.RevenueType.MONTHLY);
        revenue.setFrequencyType(Revenue.FrequencyType.SALARY);
        revenue.setFixedAmount(true);
        revenue.setFixedDate(true);
        revenue.setFixedDayOfMonth(5);
        revenue.setExpectedDate(LocalDate.of(2025, 11, 5));

        // Act
        controller.createRevenue(revenue);
        var savedRevenue = controller.getAllRevenues().get(0);

        // Assert
        assertNotNull(savedRevenue.getId(), "ID should be generated");
        assertEquals("Salário Mensal", savedRevenue.getDescription());
        assertEquals(0, new BigDecimal("5000.00").compareTo(savedRevenue.getAmount()));
        assertEquals(Revenue.RevenueType.MONTHLY, savedRevenue.getType());
        assertEquals(Revenue.FrequencyType.SALARY, savedRevenue.getFrequencyType());
        assertTrue(savedRevenue.isFixedAmount());
        assertTrue(savedRevenue.isFixedDate());
        assertEquals(5, savedRevenue.getFixedDayOfMonth());
        assertEquals(LocalDate.of(2025, 11, 5), savedRevenue.getExpectedDate());
    }

    @Test
    void shouldDeleteRevenue() {
        // Arrange
        Revenue revenue = new Revenue();
        revenue.setDescription("Bônus Anual");
        revenue.setAmount(new BigDecimal("10000.00"));
        revenue.setType(Revenue.RevenueType.ANNUAL);
        revenue.setFrequencyType(Revenue.FrequencyType.BENEFIT);
        revenue.setExpectedDate(LocalDate.of(2025, 12, 20));

        // Act
        controller.createRevenue(revenue);
        String id = controller.getAllRevenues().get(0).getId();
        controller.deleteRevenue(id);

        // Assert
        assertTrue(controller.getAllRevenues().isEmpty(), "List should be empty after deletion");
    }
}