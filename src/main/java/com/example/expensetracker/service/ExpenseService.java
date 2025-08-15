package com.example.expensetracker.service;

import com.example.expensetracker.model.Expense;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ExpenseService {
    private final List<Expense> expenses = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public List<Expense> getAllExpenses() {
        return expenses;
    }

    public Expense addExpense(Expense expense) {
        expense.setId(idCounter.incrementAndGet());
        expenses.add(expense);
        return expense;
    }

    public boolean deleteExpense(Long id) {
        Optional<Expense> expenseOpt = expenses.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();

        if (expenseOpt.isPresent()) {
            expenses.remove(expenseOpt.get());
            return true;
        }
        return false;
    }
}