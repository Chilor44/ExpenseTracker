package com.epicode.service;

import com.epicode.model.Expense;
import com.epicode.export.Exporter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

public class ExpenseManager implements Iterable<Expense> {

    private final List<Expense> expenses;
    private static final Logger logger = Logger.getLogger(ExpenseManager.class.getName());

    public ExpenseManager() {
        this.expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        if (expense == null) {
            logger.warning("Attempted to add null expense.");
            return;
        }
        expenses.add(expense);
        logger.info("Added expense: " + expense);
    }

    public boolean removeExpense(Expense expense) {
        boolean removed = expenses.remove(expense);
        if (removed) {
            logger.info("Removed expense: " + expense);
        } else {
            logger.warning("Attempted to remove non-existent expense: " + expense);
        }
        return removed;
    }

    public List<Expense> getExpenses() {
        return Collections.unmodifiableList(expenses);
    }

    public double getTotal() {
        return expenses.stream()
                       .mapToDouble(Expense::getAmount)
                       .sum();
    }

    public void exportExpenses(Exporter exporter, String path) throws IOException {
        if (exporter == null || path == null || path.isEmpty()) {
            logger.warning("Exporter or path is invalid.");
            throw new IllegalArgumentException("Exporter and path must not be null or empty.");
        }

        try {
            exporter.export(expenses, path);
            logger.info("Exported expenses to: " + path);
        } catch (IOException e) {
            logger.severe("Failed to export expenses: " + e.getMessage());
            throw e;
        }
    }

    public List<Expense> getExpensesByCategory(String categoryName) {
    return expenses.stream()
            .filter(e -> e.getCategory().getName().equalsIgnoreCase(categoryName))
            .toList(); 
    }

    @Override
    public Iterator<Expense> iterator() {
        return expenses.iterator(); // or use a custom ExpenseIterator
    }
}
