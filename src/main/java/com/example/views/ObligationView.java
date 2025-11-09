package com.example.views;

import com.example.model.Obligation;
import com.example.model.Installment;
import java.util.List;

public class ObligationView {
    public void showObligationsList(List<Obligation> obligations) {
        System.out.println("\n=== Lista de Obrigações ===");
        obligations.forEach(this::showObligation);
    }

    public void showObligation(Obligation obligation) {
        System.out.println("\nDescrição: " + obligation.getDescription());
        System.out.println("Valor Total: R$ " + obligation.getTotalAmount());
        System.out.println("Status: " + obligation.getStatus());
        System.out.println("Categoria: " + obligation.getCategory().getName());
        System.out.println("Prioridade: " + obligation.getPriority());
        
        if (obligation.isInstallment() && obligation.getNumberOfInstallments() > 1) {
            System.out.println("Parcelamento: " + obligation.getNumberOfInstallments() + "x de R$ " + 
                             obligation.getInstallmentAmount());
            System.out.println("\nParcelas:");
            obligation.getInstallments().forEach(this::showInstallment);
        } else {
            Installment single = obligation.getInstallments().get(0);
            System.out.println("Vencimento: " + single.getDueDate());
            System.out.println("Status: " + single.getStatus());
        }
        System.out.println("----------------------------------------");
    }

    private void showInstallment(Installment installment) {
        System.out.printf("  Parcela %d/%d: R$ %.2f - Vencimento: %s - Status: %s%n",
            installment.getInstallmentNumber(),
            installment.getTotalInstallments(),
            installment.getAmount(),
            installment.getDueDate(),
            installment.getStatus());
    }

    public void showError(String message) {
        System.err.println("Erro: " + message);
    }

    public void showSuccess(String message) {
        System.out.println("Sucesso: " + message);
    }
}