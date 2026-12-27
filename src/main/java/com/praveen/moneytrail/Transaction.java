package com.praveen.moneytrail;

import java.time.LocalDate;

public record Transaction(LocalDate date, String description, double amount, String category) {

    public Transaction {
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("category must not be blank");
        }
        description = description.trim().toUpperCase();
        category = category.trim().toUpperCase();
    }
}
