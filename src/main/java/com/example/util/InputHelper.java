package com.example.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readString(String prompt, String example) {
        while (true) {
            try {
                System.out.printf("%s (Exemplo: %s): ", prompt, example);
                String value = scanner.nextLine().trim();
                if (value.isEmpty()) {
                    System.out.println("Erro: O valor não pode estar vazio.");
                    continue;
                }
                return value;
            } catch (Exception e) {
                System.out.println("Erro ao ler entrada. Tente novamente.");
                scanner.nextLine(); // Limpa o buffer
            }
        }
    }

    public BigDecimal readMoney(String prompt, String example) {
        while (true) {
            try {
                System.out.printf("%s (Exemplo: %s): R$ ", prompt, example);
                String value = scanner.nextLine().trim().replace(",", ".");
                BigDecimal amount = new BigDecimal(value);
                if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Erro: O valor deve ser maior que zero.");
                    continue;
                }
                return amount;
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um valor monetário válido (exemplo: 99.90 ou 99,90)");
            } catch (Exception e) {
                System.out.println("Erro ao ler entrada. Tente novamente.");
            }
        }
    }

    public LocalDate readDate(String prompt, String example) {
        while (true) {
            try {
                System.out.printf("%s (Exemplo: %s): ", prompt, example);
                String value = scanner.nextLine().trim();
                LocalDate date = LocalDate.parse(value, DATE_FORMATTER);
                if (date.isBefore(LocalDate.now())) {
                    System.out.println("Erro: A data não pode ser anterior à data atual.");
                    continue;
                }
                return date;
            } catch (DateTimeParseException e) {
                System.out.println("Erro: Digite uma data válida no formato dd/MM/yyyy");
            } catch (Exception e) {
                System.out.println("Erro ao ler entrada. Tente novamente.");
            }
        }
    }

    public int readInteger(String prompt, String example, int min, int max) {
        while (true) {
            try {
                System.out.printf("%s (Exemplo: %s): ", prompt, example);
                String value = scanner.nextLine().trim();
                int number = Integer.parseInt(value);
                if (number < min || number > max) {
                    System.out.printf("Erro: O valor deve estar entre %d e %d%n", min, max);
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número inteiro válido.");
            } catch (Exception e) {
                System.out.println("Erro ao ler entrada. Tente novamente.");
            }
        }
    }

    public boolean readYesNo(String prompt, String example) {
        while (true) {
            try {
                System.out.printf("%s (Digite %s): ", prompt, example);
                String value = scanner.nextLine().trim().toUpperCase();
                if (value.equals("S") || value.equals("SIM")) {
                    return true;
                } else if (value.equals("N") || value.equals("NAO") || value.equals("NÃO")) {
                    return false;
                }
                System.out.println("Erro: Digite S para Sim ou N para Não");
            } catch (Exception e) {
                System.out.println("Erro ao ler entrada. Tente novamente.");
            }
        }
    }

    public void printHeader(String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(title);
        System.out.println("=".repeat(50));
    }

    public void printSuccess(String message) {
        System.out.println("\n✓ " + message);
    }

    public void printError(String message) {
        System.out.println("\n✗ " + message);
    }
}