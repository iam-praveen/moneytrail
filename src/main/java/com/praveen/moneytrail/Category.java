package com.praveen.moneytrail;

import java.util.Arrays;
import java.util.Optional;

public enum Category {
    FOOD("SWIGGY", "ZOMATO", "MESS", "CHAI"),
    GROCERIES("BIGBASKET", "DMART", "ZEPTO"),
    TRANSPORT("METRO", "IRCTC", "OLA", "UBER"),
    BILLS("AIRTEL", "ELECTRICITY", "JIO"),
    ENTERTAINMENT("NETFLIX", "SPOTIFY", "BOOKMYSHOW"),
    HEALTH("APOLLO", "PRACTO"),
    SHOPPING("AMAZON", "FLIPKART", "MYNTRA"),
    RENT("RENT"),
    SALARY("SALARY"),
    OTHER;

    private final String[] keywords;

    Category(String... keywords) {
        this.keywords = keywords;
    }

    private boolean matches(String description) {
        var paddedDescription = " " + description + " ";
        for(var keyword : this.keywords) {
            if(paddedDescription.contains(" " + keyword + " ")) return true;
        }
        return false;
    }

    public static Category fromDescription(String description) {
        var text = description.toUpperCase();
        return Arrays.stream(values())
                .filter(category -> category.matches(text))
                .findFirst()
                .orElse(OTHER);
    }
}