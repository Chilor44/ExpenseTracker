package com.epicode.app;

import com.epicode.model.Category;
import com.epicode.model.Expense;
import com.epicode.service.ExpenseManager;
import com.epicode.export.Exporter;
import com.epicode.export.ExporterFactory;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class ExpenseApp {

    private static final ExpenseManager manager = new ExpenseManager();
    private static final Logger logger = Logger.getLogger(ExpenseApp.class.getName());
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=== Expense Tracker ===");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addExpense();
                case "2" -> listExpenses();
                case "3" -> showTotal();
                case "4" -> filterByCategory();
                case "5" -> sortExpenses();
                case "6" -> showCategorySummary();
                case "7" -> exportExpenses();
                case "8" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("""
                
                Menu:
                1. Add expense
                2. List expenses
                3. Show total
                4. Filter expenses by category
                5. Sort expenses
                6. Summary by category
                7. Export expenses
                8. Exit
                >""");
    }

    private static void addExpense() {
        try {
            System.out.print("Description: ");
            String description = scanner.nextLine().trim();

            System.out.print("Amount: ");
            double amount = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Date (yyyy-mm-dd): ");
            LocalDate date = LocalDate.parse(scanner.nextLine().trim());

            System.out.print("Category: ");
            String categoryName = scanner.nextLine().trim();

            Expense expense = new Expense(description, amount, date, new Category(categoryName));
            manager.addExpense(expense);
            System.out.println("✅ Expense added.\n");

        } catch (NumberFormatException | DateTimeParseException e) {
            System.out.println("❌ Invalid input format. Try again.");
            logger.warning("Failed to add expense: " + e.getMessage());
        }
    }

    private static void listExpenses() {
        if (manager.getExpenses().isEmpty()) {
            System.out.println("No expenses recorded.");
        } else {
            System.out.println("--- Expenses ---");
            for (Expense e : manager) {
                System.out.println(e);
            }
        }
    }

    private static void showTotal() {
        double total = manager.getTotal();
        System.out.printf("Total expenses: €%.2f\n", total);
    }

    private static void filterByCategory() {
        System.out.print("Enter category to filter: ");
        var category = scanner.nextLine().trim();

        var filtered = manager.getExpensesByCategory(category);

        if (filtered.isEmpty()) {
            System.out.println("No expenses found for category: " + category);
        } else {
            System.out.println("Expenses in category '" + category + "':");
            filtered.forEach(System.out::println);
        }
    }

    private static void sortExpenses() {
        System.out.print("Sort by (amount/date): ");
        var input = scanner.nextLine().trim().toLowerCase();

        var sorted = switch (input) {
                case "amount" -> manager.getExpenses().stream()
                    .sorted(Comparator.comparingDouble(Expense::getAmount))
                    .toList();
                case "date" -> manager.getExpenses().stream()
                    .sorted(Comparator.comparing(Expense::getDate))
                    .toList();
                default -> {
                    System.out.println("Invalid option.");
                    yield List.<Expense>of();
                }
            };

        if (!sorted.isEmpty()) {
                System.out.println("Sorted expenses:");
                sorted.forEach(System.out::println);
        }
    }

    private static void showCategorySummary() {
        var summary = manager.getExpenses().stream()
            .collect(Collectors.groupingBy(
                e -> e.getCategory().getName(),
                Collectors.summingDouble(Expense::getAmount)
            ));

        System.out.println("Expenses by category:");
        summary.forEach((category, total) ->
            System.out.printf("- %s: €%.2f%n", category, total)
        );
    }



    private static void exportExpenses() {
        try {
            System.out.print("Export format (csv/json): ");
            String format = scanner.nextLine().trim();

            System.out.print("File path (with filename): ");
            String path = scanner.nextLine().trim();

            Exporter exporter = ExporterFactory.getExporter(format);
            manager.exportExpenses(exporter, path);
            System.out.println("✅ Expenses exported successfully.\n");

        } catch (IOException e) {
            System.out.println("❌ Failed to export: " + e.getMessage());
            logger.severe("Export error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Invalid export format.");
            logger.warning("Export failed: " + e.getMessage());
        }
    }
}
