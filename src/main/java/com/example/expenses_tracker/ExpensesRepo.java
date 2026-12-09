package com.example.expenses_tracker;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpensesRepo extends JpaRepository<Expense, Integer> {
    
}
