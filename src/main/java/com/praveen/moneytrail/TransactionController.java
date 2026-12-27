package com.praveen.moneytrail;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class TransactionController {

    @GetMapping("/api/transactions")
    public List<Transaction> getTransactions() throws IOException {

        var lines = Files.readAllLines(Path.of("data/sample-transactions.csv"));

        var result = new ArrayList<Transaction>();

        for(var line : lines.subList(1, lines.size())) {
            result.add(TransactionParser.parse(line));
        }

        return result;
    }

    @GetMapping("/api/summary/categories")
    public Map<String, Double> getCategoryTotals() throws IOException {

        var totals = new HashMap<String, Double>();

        for(var transaction : getTransactions()) {
            var current = totals.getOrDefault(transaction.category(), 0.0);
            totals.put(transaction.category(), current + transaction.amount());
        }

        return totals;
    }
}
