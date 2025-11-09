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
            System.out.println("3. Atualizar Categoria");
            System.out.println("4. Excluir Categoria");
            System.out.println("5. Cadastrar Obrigação");
            System.out.println("6. Listar Obrigações");
            System.out.println("7. Atualizar Obrigação");
            System.out.println("8. Excluir Obrigação");
            System.out.println("9. Marcar Parcela como Paga");
            System.out.println("\n=== RECEITAS ===");
            System.out.println("10. Cadastrar Receita");
            System.out.println("11. Listar Receitas");
            System.out.println("12. Atualizar Receita");
            System.out.println("13. Excluir Receita");
            System.out.println("\n0. Sair");
            
            int option = input.readInteger(
                "Escolha uma opção",
                "1",
                0,
                13
            );

            switch (option) {
                case 1:
                    cadastrarCategoria();
                    break;
                case 2:
                    listarCategorias();
                    break;
                case 3:
                    atualizarCategoria();
                    break;
                case 4:
                    excluirCategoria();
                    break;
                case 5:
                    cadastrarObrigacao();
                    break;
                case 6:
                    listarObrigacoes();
                    break;
                case 7:
                    atualizarObrigacao();
                    break;
                case 8:
                    excluirObrigacao();
                    break;
                case 9:
                    marcarParcelaPaga();
                    break;
                case 10:
                    cadastrarReceita();
                    break;
                case 11:
                    listarReceitas();
                    break;
                case 12:
                    atualizarReceita();
                    break;
                case 13:
                    excluirReceita();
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

    private static void atualizarCategoria() {
        input.printHeader("Atualizar Categoria");
        try {
            var categorias = categoryController.getAllCategories();
            if (categorias.isEmpty()) {
                input.printError("Não há categorias cadastradas!");
                return;
            }

            categorias.forEach(c -> System.out.printf("%d. %s%n", c.getId(), c.getName()));
            int categoriaId = input.readInteger("Escolha a categoria pelo número", "1", 1, categorias.size());
            var opt = categoryController.getCategoryById((long) categoriaId);
            if (opt.isEmpty()) {
                input.printError("Categoria não encontrada");
                return;
            }
            Category category = opt.get();

            if (input.readYesNo("Alterar nome? (S/N)", "S/N")) {
                category.setName(input.readString("Nome da categoria", category.getName()));
            }
            if (input.readYesNo("Alterar descrição? (S/N)", "S/N")) {
                category.setDescription(input.readString("Descrição da categoria", category.getDescription()));
            }
            if (input.readYesNo("Alterar limite mensal? (S/N)", "S/N")) {
                category.setBudgetLimit(input.readMoney("Limite mensal de gastos", category.getBudgetLimit().toString()));
            }

            categoryController.updateCategory(category);
            input.printSuccess("Categoria atualizada com sucesso!");
        } catch (Exception e) {
            input.printError("Erro ao atualizar categoria: " + e.getMessage());
        }
    }

    private static void excluirCategoria() {
        input.printHeader("Excluir Categoria");
        try {
            var categorias = categoryController.getAllCategories();
            if (categorias.isEmpty()) {
                input.printError("Não há categorias cadastradas!");
                return;
            }
            categorias.forEach(c -> System.out.printf("%d. %s%n", c.getId(), c.getName()));
            int categoriaId = input.readInteger("Escolha a categoria a excluir pelo número", "1", 1, categorias.size());
            boolean ok = categoryController.deleteCategory((long) categoriaId);
            if (ok) {
                input.printSuccess("Categoria excluída com sucesso!");
            } else {
                input.printError("Falha ao excluir categoria");
            }
        } catch (Exception e) {
            input.printError("Erro ao excluir categoria: " + e.getMessage());
        }
    }

    private static void atualizarObrigacao() {
        input.printHeader("Atualizar Obrigação");
        try {
            var obrigacoes = obligationController.getAllObligations();
            if (obrigacoes.isEmpty()) {
                input.printError("Não há obrigações cadastradas!");
                return;
            }
            obrigacoes.forEach(o -> System.out.printf("%d. %s - R$ %.2f%n", o.getId(), o.getDescription(), o.getTotalAmount()));
            int id = input.readInteger("Escolha a obrigação pelo número", "1", 1, obrigacoes.size());
            var opt = obligationController.getObligationById((long) id);
            if (opt.isEmpty()) {
                input.printError("Obrigação não encontrada");
                return;
            }
            Obligation ob = opt.get();

            if (input.readYesNo("Alterar descrição? (S/N)", "S/N")) {
                ob.setDescription(input.readString("Descrição da obrigação", ob.getDescription()));
            }
            if (input.readYesNo("Alterar valor total? (S/N)", "S/N")) {
                ob.setTotalAmount(input.readMoney("Valor total", ob.getTotalAmount().toString()));
            }
            if (input.readYesNo("Alterar data de vencimento? (S/N)", "S/N")) {
                ob.setFirstDueDate(input.readDate("Data de vencimento", ob.getFirstDueDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));
            }
            if (input.readYesNo("Alterar categoria? (S/N)", "S/N")) {
                var categorias = categoryController.getAllCategories();
                categorias.forEach(c -> System.out.printf("%d. %s%n", c.getId(), c.getName()));
                int catId = input.readInteger("Escolha a categoria pelo número", "1", 1, categorias.size());
                ob.setCategory(categoryController.getCategoryById((long) catId).orElse(ob.getCategory()));
            }
            if (input.readYesNo("Alterar parcelamento? (S/N)", "S/N")) {
                boolean parcelada = input.readYesNo("A obrigação é parcelada? (S/N)", "S/N");
                ob.setInstallment(parcelada);
                if (parcelada) {
                    int n = input.readInteger("Número de parcelas", Integer.toString(ob.getNumberOfInstallments()), 1, 48);
                    ob.setNumberOfInstallments(n);
                } else {
                    ob.setNumberOfInstallments(1);
                }
            }
            if (input.readYesNo("Alterar prioridade? (S/N)", "S/N")) {
                System.out.println("1. BAIXA\n2. MÉDIA\n3. ALTA");
                int p = input.readInteger("Prioridade", "2", 1, 3);
                ob.setPriority(p == 1 ? Obligation.Priority.LOW : p == 2 ? Obligation.Priority.MEDIUM : Obligation.Priority.HIGH);
            }

            obligationController.updateObligation(ob);
            input.printSuccess("Obrigação atualizada com sucesso!");
        } catch (Exception e) {
            input.printError("Erro ao atualizar obrigação: " + e.getMessage());
        }
    }

    private static void excluirObrigacao() {
        input.printHeader("Excluir Obrigação");
        try {
            var obrigacoes = obligationController.getAllObligations();
            if (obrigacoes.isEmpty()) {
                input.printError("Não há obrigações cadastradas!");
                return;
            }
            obrigacoes.forEach(o -> System.out.printf("%d. %s - R$ %.2f%n", o.getId(), o.getDescription(), o.getTotalAmount()));
            int id = input.readInteger("Escolha a obrigação a excluir pelo número", "1", 1, obrigacoes.size());
            boolean ok = obligationController.deleteObligation((long) id);
            if (ok) {
                input.printSuccess("Obrigação excluída com sucesso!");
            } else {
                input.printError("Falha ao excluir obrigação");
            }
        } catch (Exception e) {
            input.printError("Erro ao excluir obrigação: " + e.getMessage());
        }
    }

    private static void atualizarReceita() {
        input.printHeader("Atualizar Receita");
        try {
            var receitas = revenueController.getAllRevenues();
            if (receitas.isEmpty()) {
                input.printError("Não há receitas cadastradas!");
                return;
            }
            for (int i = 0; i < receitas.size(); i++) {
                var r = receitas.get(i);
                System.out.printf("%d. %s - R$ %.2f (id=%s)%n", i + 1, r.getDescription(), r.getAmount(), r.getId());
            }
            int idx = input.readInteger("Escolha a receita pelo número", "1", 1, receitas.size()) - 1;
            var rev = receitas.get(idx);

            if (input.readYesNo("Alterar descrição? (S/N)", "S/N")) {
                rev.setDescription(input.readString("Descrição da receita", rev.getDescription()));
            }
            if (input.readYesNo("Alterar valor? (S/N)", "S/N")) {
                rev.setAmount(input.readMoney("Valor", rev.getAmount().toString()));
            }
            if (input.readYesNo("Alterar tipo/frequência/data? (S/N)", "S/N")) {
                System.out.println("Tipos disponíveis:");
                for (Revenue.RevenueType type : Revenue.RevenueType.values()) {
                    System.out.printf("%d. %s%n", type.ordinal() + 1, type.getDescription());
                }
                int tipoIndex = input.readInteger("Escolha o tipo de receita", "1", 1, Revenue.RevenueType.values().length);
                rev.setType(Revenue.RevenueType.values()[tipoIndex - 1]);

                System.out.println("Frequências disponíveis:");
                for (Revenue.FrequencyType freq : Revenue.FrequencyType.values()) {
                    System.out.printf("%d. %s%n", freq.ordinal() + 1, freq.getDescription());
                }
                int freqIndex = input.readInteger("Escolha a categoria", "1", 1, Revenue.FrequencyType.values().length);
                rev.setFrequencyType(Revenue.FrequencyType.values()[freqIndex - 1]);

                if (rev.getType() == Revenue.RevenueType.MONTHLY) {
                    rev.setFixedAmount(input.readYesNo("O valor é fixo? (S/N)", "S/N"));
                    rev.setFixedDate(input.readYesNo("A data é fixa? (S/N)", "S/N"));
                    if (rev.isFixedDate()) {
                        rev.setFixedDayOfMonth(input.readInteger("Dia do mês para recebimento", Integer.toString(rev.getFixedDayOfMonth()), 1, 31));
                        rev.setExpectedDate(LocalDate.now().withDayOfMonth(rev.getFixedDayOfMonth()));
                    } else {
                        rev.setExpectedDate(input.readDate("Data prevista para recebimento", rev.getExpectedDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));
                    }
                } else {
                    rev.setExpectedDate(input.readDate("Data prevista para recebimento", rev.getExpectedDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));
                }
            }

            revenueController.updateRevenue(rev);
            input.printSuccess("Receita atualizada com sucesso!");
        } catch (Exception e) {
            input.printError("Erro ao atualizar receita: " + e.getMessage());
        }
    }

    private static void excluirReceita() {
        input.printHeader("Excluir Receita");
        try {
            var receitas = revenueController.getAllRevenues();
            if (receitas.isEmpty()) {
                input.printError("Não há receitas cadastradas!");
                return;
            }
            for (int i = 0; i < receitas.size(); i++) {
                var r = receitas.get(i);
                System.out.printf("%d. %s - R$ %.2f (id=%s)%n", i + 1, r.getDescription(), r.getAmount(), r.getId());
            }
            int idx = input.readInteger("Escolha a receita a excluir pelo número", "1", 1, receitas.size()) - 1;
            var r = receitas.get(idx);
            revenueController.deleteRevenue(r.getId());
            input.printSuccess("Receita excluída com sucesso!");
        } catch (Exception e) {
            input.printError("Erro ao excluir receita: " + e.getMessage());
        }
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