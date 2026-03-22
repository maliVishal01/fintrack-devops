package com.SpringBootMVC.fintrack.service;

import com.SpringBootMVC.fintrack.DTO.ExpenseDTO;
import com.SpringBootMVC.fintrack.DTO.FilterDTO;
import com.SpringBootMVC.fintrack.entity.Expense;

import java.util.List;

public interface ExpenseService {
    Expense findExpenseById(int id);
    void save(ExpenseDTO expenseDTO);
    void update(ExpenseDTO expenseDTO);
    List<Expense> findAllExpenses();
    List<Expense> findAllExpensesByClientId(int id);
    void deleteExpenseById(int id);
    List<Expense> findFilterResult(FilterDTO filter);

}
