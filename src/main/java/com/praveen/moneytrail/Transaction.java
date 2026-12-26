package com.praveen.moneytrail;

import java.time.LocalDate;

public record Transaction(LocalDate date, String description, double amount) {

    public Transaction {
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
        description = description.trim().toUpperCase();
    }
}
