package com.bank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Immutable transaction record capturing all details of a banking operation.
 * Single Responsibility: only holds and formats transaction data.
 */
public class Transaction {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String transactionId;
    private final LocalDateTime timestamp;
    private final TransactionType type;
    private final double amount;
    private final double balanceBefore;
    private final double balanceAfter;
    private final TransactionStatus status;
    private final String failureReason;

    public Transaction(String transactionId, LocalDateTime timestamp, TransactionType type,
                       double amount, double balanceBefore, double balanceAfter,
                       TransactionStatus status, String failureReason) {
        this.transactionId = transactionId;
        this.timestamp = timestamp;
        this.type = type;
        this.amount = amount;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.status = status;
        this.failureReason = failureReason;
    }


    public String getTransactionId() {
        return transactionId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceBefore() {
        return balanceBefore;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getFailureReason() {
        return failureReason;
    }

    @Override
    public String toString() {
        String base = String.format("  [%s] %s | %s | Amount: $%.2f | Before: $%.2f | After: $%.2f | %s",
                transactionId, timestamp.format(FORMATTER), type, amount, balanceBefore, balanceAfter, status);
        if (status == TransactionStatus.FAILED && failureReason != null) {
            base += " (" + failureReason + ")";
        }
        return base;
    }
}
