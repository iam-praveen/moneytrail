package com.praveen.moneytrail;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        var lines = List.of(
                "2026-12-01,SWIGGY ORDER 8841,-450.00",
                "2026-12-02,SALARY DECEMBER,85000.00",
                "2026-12-03,UBER TRIP,-230.50"
        );

        for (var line : lines) {
            System.out.println(TransactionParser.parse(line));
        }
    }
}
