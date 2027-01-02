package com.praveen.moneytrail;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class TransactionParser {

    public static ParseResult parse(int lineNumber, String line) {
        var parts = line.split(",");
        if(parts.length < 3) {
            return new ParseResult.Rejected(lineNumber, "missing columns");
        }
        try {
            var date = LocalDate.parse(parts[0].trim());
            var description = parts[1].trim();
            var amount = new BigDecimal(parts[2].trim());
            var category = Category.fromDescription(description);
            return new ParseResult.Parsed(new Transaction(date, description, amount, category));
        } catch(DateTimeParseException e) {
            return new ParseResult.Rejected(lineNumber, "Not a date");
        } catch(NumberFormatException e) {
            return new ParseResult.Rejected(lineNumber, "Not a number");
        } catch(IllegalArgumentException e) {
            return new ParseResult.Rejected(lineNumber, e.getMessage());
        }

    }
}
