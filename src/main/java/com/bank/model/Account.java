package com.bank.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Account {

    private final String accountNumber;
    private final String customerName;
    private final AccountType accountType;
    private double balance;
    private final List<Transaction> transactionHistory;
    private int monthlyTransactionCount;
    private int monthlyWithdrawalCount;

    protected Account(String accountNumber, String customerName, AccountType accountType, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.accountType = accountType;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        this.monthlyTransactionCount = 0;
        this.monthlyWithdrawalCount = 0;
    }

    public Transaction deposit(double amount) {
        if (amount <= 0) {
            return createFailedTransaction(TransactionType.DEPOSIT, amount, "Deposit amount must be positive");
        }
        double before = this.balance;
        this.balance += amount;
        monthlyTransactionCount++;
        return createSuccessTransaction(TransactionType.DEPOSIT, amount, before, this.balance);
    }

    public Transaction withdraw(double amount) {
        if (amount <= 0) {
            return createFailedTransaction(TransactionType.WITHDRAWAL, amount, "Withdrawal amount must be positive");
        }

        String validationError = validateWithdrawal(amount);
        if (validationError != null) {
            return createFailedTransaction(TransactionType.WITHDRAWAL, amount, validationError);
        }

        double fee = getTransactionFee();
        double totalDeduction = amount + fee;

        if (totalDeduction > this.balance) {
            return createFailedTransaction(TransactionType.WITHDRAWAL, amount, "Insufficient funds" + (fee > 0 ? " (including $" + String.format("%.2f", fee) + " transaction fee)" : ""));
        }

        double before = this.balance;
        this.balance -= totalDeduction;
        monthlyTransactionCount++;
        monthlyWithdrawalCount++;
        return createSuccessTransaction(TransactionType.WITHDRAWAL, amount, before, this.balance);
    }

    public Transaction transferOut(double amount) {
        if (amount <= 0) {
            return createFailedTransaction(TransactionType.TRANSFER, amount, "Transfer amount must be positive");
        }

        String validationError = validateWithdrawal(amount);
        if (validationError != null) {
            return createFailedTransaction(TransactionType.TRANSFER, amount, validationError);
        }

        double fee = getTransactionFee();
        double totalDeduction = amount + fee;

        if (totalDeduction > this.balance) {
            return createFailedTransaction(TransactionType.TRANSFER, amount,
                    "Insufficient funds in source account"
                            + (fee > 0 ? " (including $" + String.format("%.2f", fee) + " transaction fee)" : ""));
        }

        double before = this.balance;
        this.balance -= totalDeduction;
        monthlyTransactionCount++;
        monthlyWithdrawalCount++;
        return createSuccessTransaction(TransactionType.TRANSFER, amount, before, this.balance);
    }

    public Transaction transferIn(double amount) {
        double before = this.balance;
        this.balance += amount;
        monthlyTransactionCount++;
        return createSuccessTransaction(TransactionType.TRANSFER, amount, before, this.balance);
    }

    protected abstract String validateWithdrawal(double amount);

    protected abstract double getTransactionFee();


    protected Transaction createSuccessTransaction(TransactionType type, double amount,
                                                   double balanceBefore, double balanceAfter) {
        Transaction txn = new Transaction(
                generateTransactionId(), LocalDateTime.now(), type,
                amount, balanceBefore, balanceAfter, TransactionStatus.SUCCESS, null
        );
        transactionHistory.add(txn);
        return txn;
    }

    protected Transaction createFailedTransaction(TransactionType type, double amount, String reason) {
        Transaction txn = new Transaction(
                generateTransactionId(), LocalDateTime.now(), type,
                amount, this.balance, this.balance, TransactionStatus.FAILED, reason
        );
        transactionHistory.add(txn);
        return txn;
    }

    private String generateTransactionId() {
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public void resetMonthlyCounters() {
        this.monthlyTransactionCount = 0;
        this.monthlyWithdrawalCount = 0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }

    public int getMonthlyTransactionCount() {
        return monthlyTransactionCount;
    }

    public int getMonthlyWithdrawalCount() {
        return monthlyWithdrawalCount;
    }

    protected void addTransactionRecord(Transaction txn) {
        this.transactionHistory.add(txn);
    }

    protected void incrementMonthlyTransactionCount() {
        this.monthlyTransactionCount++;
    }

    @Override
    public String toString() {
        return String.format("Account[%s] %s | Owner: %s | Balance: $%.2f",
                accountNumber, accountType, customerName, balance);
    }
}
