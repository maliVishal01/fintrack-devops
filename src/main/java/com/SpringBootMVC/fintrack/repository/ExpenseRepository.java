package com.SpringBootMVC.fintrack.repository;

import com.SpringBootMVC.fintrack.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    List<Expense> findByClientId(int id);
}
