package com.example.expenses_tracker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class ExpensesController {
    private final ExpensesRepo Repo;

    public ExpensesController(ExpensesRepo Repo) {
        this.Repo = Repo;
    }

    @GetMapping("/expenses")
    public List<Expense> getExpenses() {
        return Repo.findAll();
    }
    @GetMapping("/expenses/total")
    public double getTotalExpenses() {
        return Repo.findAll().stream().mapToDouble(Expense::getAmount).sum();
    }
    

    @PostMapping("/expenses")
    public Expense addExpense(@RequestBody Expense expense) {
        return Repo.save(expense);
    }

    @DeleteMapping("/expenses/{id}")
    public void deleteExpense(@PathVariable int id) {
        Repo.deleteById(id);
    }
}
