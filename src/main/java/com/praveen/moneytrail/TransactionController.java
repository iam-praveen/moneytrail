package com.praveen.moneytrail;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TransactionController {

    @GetMapping("/api/transactions")
    public List<Transaction> getTransactions() {
        var lines = List.of("2026-12-01,SWIGGY ORDER 8841,-450.00",
                "2026-12-02,SALARY DECEMBER,85000.00",
                "2026-12-03,UBER TRIP,-230.50");

        var result = new ArrayList<Transaction>();

        for(var line : lines) {
            result.add(TransactionParser.parse(line));
        }
        return result;
    }
}
