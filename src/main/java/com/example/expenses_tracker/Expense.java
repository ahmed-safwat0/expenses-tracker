package com.example.expenses_tracker;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Expense {
    private String name;
    private double amount;
    private String date;
    private String category;
    private String description;
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private int id;

    public Expense(String name, double amount, String date, String category, String description) {
        this.name = name;
        this.amount = amount;
        this.date = date;
        this.category = category;
        this.description = description;
    }
    public Expense() {
        // Default constructor for JPA
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return "Expense{" +
                "name='" + name + '\'' +
                ", amount=" + amount +
                ", date='" + date + '\'' +
                ", category='" + category + '\'' +
                ", description='" + description +
                '}';
    }
}
