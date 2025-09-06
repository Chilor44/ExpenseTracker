package com.epicode.expensetracker.service;

import com.epicode.service.ExpenseManager;
import com.epicode.model.Category;
import com.epicode.model.Expense;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ExpenseManagerTest {
    private ExpenseManager manager;

    @BeforeEach
    public void setup() {
        manager = new ExpenseManager();
    }

    @Test
    public void testAddExpense() {
        Expense expense = new Expense("Coffee", 2.5, LocalDate.now(), new Category("Food"));
        manager.addExpense(expense);
        assertTrue(manager.getExpenses().contains(expense));
    }

    @Test
    public void testRemoveExpense() {
        Expense expense = new Expense("Bus", 1.8, LocalDate.now(), new Category("Transport"));
        manager.addExpense(expense);
        boolean removed = manager.removeExpense(expense);
        assertTrue(removed);
        assertFalse(manager.getExpenses().contains(expense));
    }

    @Test
    public void testGetTotal() {
        manager.addExpense(new Expense("A", 5.0, LocalDate.now(), new Category("Misc")));
        manager.addExpense(new Expense("B", 3.0, LocalDate.now(), new Category("Misc")));
        assertEquals(8.0, manager.getTotal(), 0.001);
    }
}

