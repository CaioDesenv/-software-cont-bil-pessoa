package com.example.views;

import com.example.model.Category;
import java.util.List;

public class CategoryView {
    public void showCategoriesList(List<Category> categories) {
        System.out.println("\n=== Lista de Categorias ===");
        categories.forEach(this::showCategory);
    }

    public void showCategory(Category category) {
        System.out.println("\nID: " + category.getId());
        System.out.println("Nome: " + category.getName());
        System.out.println("Descrição: " + category.getDescription());
        System.out.println("Limite: R$ " + category.getBudgetLimit());
        System.out.println("------------------------");
    }

    public void showError(String message) {
        System.err.println("Erro: " + message);
    }

    public void showSuccess(String message) {
        System.out.println("Sucesso: " + message);
    }
}