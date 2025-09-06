package com.epicode.model;

import java.time.LocalDate;
import java.util.Objects;

public class Expense {

    private String description;
    private double amount;
    private LocalDate date;
    private Category category;

    public Expense(String description, double amount, LocalDate date, Category category) {
        this.description = sanitize(description);
        this.amount = amount;
        this.date = date;
        this.category = category;
    }

    private String sanitize(String input) {
        // Basic input sanitization
        return input == null ? "" : input.trim().replaceAll("[\\n\\r]", "");
    }

    
    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public Category getCategory() {
        return category;
    }

    // Optional: useful for sorting, filtering, exporting
    @Override
    public String toString() {
        return String.format("Expense[description='%s', amount=%.2f, date=%s, category=%s]",
                description, amount, date, category.getName());
    }

    // Optional: override equals & hashCode for testing or list removal
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Expense)) return false;
        Expense expense = (Expense) o;
        return Double.compare(expense.amount, amount) == 0 &&
               Objects.equals(description, expense.description) &&
               Objects.equals(date, expense.date) &&
               Objects.equals(category, expense.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, amount, date, category);
    }
}
