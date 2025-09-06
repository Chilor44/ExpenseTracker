package com.epicode.service;

import com.epicode.model.Expense;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ExpenseIterator implements Iterator<Expense> {

    private final List<Expense> expenses;
    private int position = 0;

    public ExpenseIterator(List<Expense> expenses) {
        this.expenses = expenses;
    }

    @Override
    public boolean hasNext() {
        return position < expenses.size();
    }

    @Override
    public Expense next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more expenses.");
        }
        return expenses.get(position++);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Remove operation not supported.");
    }
}
