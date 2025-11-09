package com.example;

import com.example.controller.CategoryController;
import com.example.controller.ObligationController;
import com.example.controller.RevenueController;
import com.example.model.Category;
import com.example.model.Obligation;
import com.example.model.Revenue;
import com.example.views.CategoryView;
import com.example.views.ObligationView;
import com.example.views.RevenueView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import com.example.util.InputHelper;

public class Main {
    private static CategoryController categoryController;
    private static ObligationController obligationController;
    private static RevenueController revenueController;
    private static CategoryView categoryView;
    private static ObligationView obligationView;
    private static RevenueView revenueView;
    private static Scanner scanner;
    private static InputHelper input;

    public static void main(String[] args) {
        // Inicialização dos componentes
        categoryController = new CategoryController();
        obligationController = new ObligationController();
        revenueController = new RevenueController();
        categoryView = new CategoryView();
        obligationView = new ObligationView();
        revenueView = new RevenueView();
        scanner = new Scanner(System.in);
        input = new InputHelper(scanner);

        boolean running = true;
        while (running) {
            input.printHeader("Sistema de Controle Financeiro");
            System.out.println("=== DESPESAS ===");
            System.out.println("1. Cadastrar Categoria de Despesa");
            System.out.println("2. Listar Categorias de Despesa");
            System.out.println("3. Cadastrar Obrigação");
            System.out.println("4. Listar Obrigações");
            System.out.println("5. Marcar Parcela como Paga");
            System.out.println("\n=== RECEITAS ===");
            System.out.println("6. Cadastrar Receita");
            System.out.println("7. Listar Receitas");
            System.out.println("\n0. Sair");
            
            int option = input.readInteger(
                "Escolha uma opção",
                "1",
                0,
                7
            );

            switch (option) {
                case 1:
                    cadastrarCategoria();
                    break;
                case 2:
                    listarCategorias();
                    break;
                case 3:
                    cadastrarObrigacao();
                    break;
                case 4:
                    listarObrigacoes();
                    break;
                case 5:
                    marcarParcelaPaga();
                    break;
                case 6:
                    cadastrarReceita();
                    break;
                case 7:
                    listarReceitas();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }

    private static void cadastrarCategoria() {
        input.printHeader("Cadastro de Categoria");
        
        try {
            Category category = new Category();
            
            category.setName(input.readString(
                "Nome da categoria",
                "Alimentação"
            ));
            
            category.setDescription(input.readString(
                "Descrição da categoria",
                "Gastos com alimentação em geral"
            ));
            
            category.setBudgetLimit(input.readMoney(
                "Limite mensal de gastos",
                "1000.00"
            ));
            
            categoryController.createCategory(category);
            input.printSuccess("Categoria cadastrada com sucesso!");
        } catch (Exception e) {
            input.printError("Erro ao cadastrar categoria: " + e.getMessage());
        }
    }

    private static void listarCategorias() {
        categoryView.showCategoriesList(categoryController.getAllCategories());
    }

    private static void cadastrarObrigacao() {
        input.printHeader("Cadastro de Obrigação");
        
        try {
            // Verificar se existem categorias
            var categorias = categoryController.getAllCategories();
            if (categorias.isEmpty()) {
                input.printError("É necessário cadastrar uma categoria primeiro!");
                return;
            }

            Obligation obligation = new Obligation();
            
            obligation.setDescription(input.readString(
                "Descrição da obrigação",
                "Conta de luz"
            ));
            
            obligation.setTotalAmount(input.readMoney(
                "Valor total",
                "150.00"
            ));
            
            obligation.setFirstDueDate(input.readDate(
                "Data de vencimento",
                "25/11/2025"
            ));
            
            // Mostrar categorias disponíveis
            System.out.println("\nCategorias disponíveis:");
            categorias.forEach(c -> System.out.printf("%d. %s (Limite: R$ %.2f)%n", 
                c.getId(), c.getName(), c.getBudgetLimit()));
            
            int categoriaId = input.readInteger(
                "Escolha a categoria pelo número",
                "1",
                1,
                categorias.size()
            );
            
            obligation.setCategory(categoryController.getCategoryById((long) categoriaId)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada")));
            
            obligation.setInstallment(input.readYesNo(
                "A obrigação é parcelada?",
                "S para Sim, N para Não"
            ));
            
            if (obligation.isInstallment()) {
                obligation.setNumberOfInstallments(input.readInteger(
                    "Número de parcelas",
                    "12",
                    1,
                    48
                ));
            } else {
                obligation.setNumberOfInstallments(1);
            }
            
            System.out.println("\nEscolha a prioridade:");
            System.out.println("1. BAIXA  - Pode atrasar se necessário");
            System.out.println("2. MÉDIA  - Evitar atrasar");
            System.out.println("3. ALTA   - Nunca deve atrasar");
            
            int prioridade = input.readInteger("Prioridade", "2", 1, 3);
            obligation.setPriority(switch (prioridade) {
                case 1 -> Obligation.Priority.LOW;
                case 2 -> Obligation.Priority.MEDIUM;
                default -> Obligation.Priority.HIGH;
            });
            
            obligationController.createObligation(obligation);
            
            // Mostrar resumo da obrigação cadastrada
            if (obligation.isInstallment()) {
                input.printSuccess(String.format(
                    "Obrigação cadastrada: %s - %d parcelas de R$ %.2f",
                    obligation.getDescription(),
                    obligation.getNumberOfInstallments(),
                    obligation.getInstallmentAmount()
                ));
            } else {
                input.printSuccess(String.format(
                    "Obrigação cadastrada: %s - Valor: R$ %.2f",
                    obligation.getDescription(),
                    obligation.getTotalAmount()
                ));
            }
        } catch (Exception e) {
            input.printError("Erro ao cadastrar obrigação: " + e.getMessage());
        }
    }

    private static void listarObrigacoes() {
        obligationView.showObligationsList(obligationController.getAllObligations());
    }

    private static void cadastrarReceita() {
        input.printHeader("Cadastro de Receita");
        
        try {
            Revenue revenue = new Revenue();
            
            // Tipo de Receita (Mensal, Anual, Esporádica)
            System.out.println("\nTipo de Receita:");
            for (Revenue.RevenueType type : Revenue.RevenueType.values()) {
                System.out.printf("%d. %s%n", type.ordinal() + 1, type.getDescription());
            }
            
            int tipoIndex = input.readInteger(
                "Escolha o tipo de receita",
                "1",
                1,
                Revenue.RevenueType.values().length
            );
            revenue.setType(Revenue.RevenueType.values()[tipoIndex - 1]);
            
            // Frequência da Receita (Salário, Benefício, etc)
            System.out.println("\nCategoria da Receita:");
            for (Revenue.FrequencyType freq : Revenue.FrequencyType.values()) {
                System.out.printf("%d. %s%n", freq.ordinal() + 1, freq.getDescription());
            }
            
            int freqIndex = input.readInteger(
                "Escolha a categoria",
                "1",
                1,
                Revenue.FrequencyType.values().length
            );
            revenue.setFrequencyType(Revenue.FrequencyType.values()[freqIndex - 1]);
            
            // Descrição
            revenue.setDescription(input.readString(
                "Descrição da receita",
                "Salário Empresa XYZ"
            ));
            
            // Valor
            revenue.setAmount(input.readMoney(
                "Valor",
                "3500.00"
            ));
            
            // Se for receita mensal, pergunta sobre valor e data fixos
            if (revenue.getType() == Revenue.RevenueType.MONTHLY) {
                revenue.setFixedAmount(input.readYesNo(
                    "O valor é fixo?",
                    "S para Sim, N para Não"
                ));
                
                revenue.setFixedDate(input.readYesNo(
                    "A data é fixa?",
                    "S para Sim, N para Não"
                ));
                
                if (revenue.isFixedDate()) {
                    revenue.setFixedDayOfMonth(input.readInteger(
                        "Dia do mês para recebimento",
                        "5",
                        1,
                        31
                    ));
                    revenue.setExpectedDate(LocalDate.now()
                        .withDayOfMonth(revenue.getFixedDayOfMonth()));
                } else {
                    revenue.setExpectedDate(input.readDate(
                        "Data prevista para recebimento",
                        "25/11/2025"
                    ));
                }
            } else {
                revenue.setExpectedDate(input.readDate(
                    "Data prevista para recebimento",
                    "25/11/2025"
                ));
            }
            
            revenueController.createRevenue(revenue);
            
            input.printSuccess(String.format(
                "Receita cadastrada: %s - R$ %.2f - %s",
                revenue.getDescription(),
                revenue.getAmount(),
                revenue.getType().getDescription()
            ));
            
        } catch (Exception e) {
            input.printError("Erro ao cadastrar receita: " + e.getMessage());
        }
    }

    private static void listarReceitas() {
        input.printHeader("Lista de Receitas");
        
        try {
            var receitas = revenueController.getAllRevenues();
            if (receitas.isEmpty()) {
                input.printError("Não há receitas cadastradas!");
                return;
            }
            
            revenueView.showRevenuesList(receitas);
        } catch (Exception e) {
            input.printError("Erro ao listar receitas: " + e.getMessage());
        }
    }

    private static void marcarParcelaPaga() {
        input.printHeader("Marcar Parcela como Paga");
        
        try {
            var obrigacoes = obligationController.getAllObligations();
            if (obrigacoes.isEmpty()) {
                input.printError("Não há obrigações cadastradas!");
                return;
            }

            System.out.println("\nObrigações e suas parcelas:");
            obrigacoes.forEach(o -> {
                System.out.printf("%n[Obrigação #%d] %s - Total: R$ %.2f%n",
                    o.getId(), o.getDescription(), o.getTotalAmount());
                
                o.getInstallments().forEach(i -> 
                    System.out.printf("  [Parcela #%d] %d/%d - R$ %.2f - Vence em: %s - Status: %s%n",
                        i.getId(),
                        i.getInstallmentNumber(),
                        i.getTotalInstallments(),
                        i.getAmount(),
                        i.getDueDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                        i.getStatus()));
            });

            int obligationId = input.readInteger(
                "\nDigite o número da obrigação (coluna #)",
                "1",
                1,
                Integer.MAX_VALUE
            );
            
            int installmentId = input.readInteger(
                "Digite o número da parcela (coluna #)",
                "1",
                1,
                Integer.MAX_VALUE
            );
            
            obligationController.updateInstallmentStatus(
                (long) obligationId,
                (long) installmentId,
                com.example.model.Installment.Status.PAID
            );
            
            input.printSuccess("Parcela marcada como paga!");
        } catch (Exception e) {
            input.printError("Erro ao marcar parcela como paga: " + e.getMessage());
        }
    }
}