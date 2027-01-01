package com.praveen.moneytrail;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transaction(LocalDate date, String description, BigDecimal amount, Category category) {

    public Transaction {
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description must not be blank");
        }
        if (category == null) {
            throw new IllegalArgumentException("category must not be null");
        }
        description = description.trim().toUpperCase();
    }
}
