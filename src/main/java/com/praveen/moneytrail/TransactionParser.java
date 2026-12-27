package com.praveen.moneytrail;

import java.time.LocalDate;

public class TransactionParser {

    public static Transaction parse(String line) {
        var parts = line.split(",");
        var date = LocalDate.parse(parts[0].trim());
        var description = parts[1].trim();
        var amount = Double.parseDouble(parts[2].trim());
        var category = parts[3].trim();
        return new Transaction(date, description, amount, category);
    }
}
