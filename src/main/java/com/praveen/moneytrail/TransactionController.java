package com.praveen.moneytrail;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;
import java.math.BigDecimal;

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
    public Map<Category, BigDecimal> getCategoryTotals() throws IOException {

        var totals = new TreeMap<Category, BigDecimal>();

        for(var transaction : getTransactions()) {
            var current = totals.getOrDefault(transaction.category(), BigDecimal.ZERO);
            totals.put(transaction.category(), current.add(transaction.amount()));
        }

        return totals;
    }

    @GetMapping("/api/expenses/top")
    public List<Transaction> getTopExpenses() throws IOException {
        return this.getExpenses().stream()
                .sorted(Comparator.comparing(Transaction::amount))
                .limit(10)
                .toList();
    }

    @GetMapping("/api/summary/monthly")
    public Map<YearMonth, BigDecimal> getMonthlySpending() throws IOException {
        return this.getExpenses().stream()
                .collect(Collectors.groupingBy(
                        transaction -> YearMonth.from(transaction.date()),
                        TreeMap::new,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Transaction::amount,
                                BigDecimal::add
                        )
                ));
    }

    private List<Transaction> getExpenses() throws IOException {
        return getTransactions().stream()
                .filter(transaction -> transaction.amount().signum() < 0)
                .toList();
    }
}
