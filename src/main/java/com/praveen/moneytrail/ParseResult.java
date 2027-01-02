package com.praveen.moneytrail;

public sealed interface ParseResult {
        record Parsed(Transaction transaction) implements ParseResult {}
    record Rejected(int lineNumber, String reason) implements ParseResult {}
}
