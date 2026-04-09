package com.bank.service;

import com.bank.model.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Bank {

    private final Map<String, Account> accounts;
    private int accountSequence;

    public Bank() {
        this.accounts = new LinkedHashMap<>();
        this.accountSequence = 0;
    }

    /**
     * Opens a new account. Factory method selects the correct concrete type.
     */
    public Account openAccount(String customerName, AccountType accountType, double initialDeposit) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be blank");
        }
        if (initialDeposit < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative");
        }
        if (accountType == AccountType.SAVINGS && initialDeposit < 100.00) {
            throw new IllegalArgumentException("Savings account requires a minimum initial deposit of $100.00");
        }

        String accountNumber = generateAccountNumber();
        Account account;

        switch (accountType) {
            case CHECKING:
                account = new CheckingAccount(accountNumber, customerName, initialDeposit);
                break;
            case SAVINGS:
                account = new SavingsAccount(accountNumber, customerName, initialDeposit);
                break;
            default:
                throw new IllegalArgumentException("Unsupported account type: " + accountType);
        }

        accounts.put(accountNumber, account);
        System.out.println(">> Opened " + accountType + " account " + accountNumber + " for " + customerName
                + " with initial deposit $" + String.format("%.2f", initialDeposit));
        return account;
    }

    /**
     * Closes an account only if its balance is zero.
     */
    public boolean closeAccount(String accountNumber) {
        Account account = getAccountOrThrow(accountNumber);

        if (Math.abs(account.getBalance()) > 0.001) {
            System.out.println(">> Cannot close account " + accountNumber
                    + ": balance is $" + String.format("%.2f", account.getBalance()) + " (must be $0.00)");
            return false;
        }

        accounts.remove(accountNumber);
        System.out.println(">> Closed account " + accountNumber);
        return true;
    }

    /**
     * Deposits funds into an account.
     */
    public Transaction deposit(String accountNumber, double amount) {
        Account account = getAccountOrThrow(accountNumber);
        Transaction txn = account.deposit(amount);
        printTransactionResult("DEPOSIT", accountNumber, txn);
        return txn;
    }

    /**
     * Withdraws funds from an account, respecting account-specific rules.
     */
    public Transaction withdraw(String accountNumber, double amount) {
        Account account = getAccountOrThrow(accountNumber);
        Transaction txn = account.withdraw(amount);
        printTransactionResult("WITHDRAWAL", accountNumber, txn);
        return txn;
    }

    /**
     * Transfers funds between two accounts.
     * Delegates rule validation to the source Account's transferOut method.
     * If the debit fails, the credit is never attempted (atomic).
     */
    public List<Transaction> transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        Account fromAccount = getAccountOrThrow(fromAccountNumber);
        Account toAccount = getAccountOrThrow(toAccountNumber);

        if (fromAccountNumber.equals(toAccountNumber)) {
            Transaction failed = fromAccount.transferOut(0); // will fail with positive check
            System.out.println(">> TRANSFER FAILED: Cannot transfer to the same account");
            // Record a proper failed transaction
            return List.of(failed);
        }

        // Attempt debit from source (all business rules enforced inside Account)
        Transaction debitTxn = fromAccount.transferOut(amount);

        if (debitTxn.getStatus() == TransactionStatus.FAILED) {
            System.out.println(">> TRANSFER $" + String.format("%.2f", amount) + " from "
                    + fromAccountNumber + " to " + toAccountNumber + " — FAILED: " + debitTxn.getFailureReason());
            return List.of(debitTxn);
        }

        // Debit succeeded — credit the destination
        Transaction creditTxn = toAccount.transferIn(amount);

        System.out.println(">> TRANSFER $" + String.format("%.2f", amount) + " from "
                + fromAccountNumber + " to " + toAccountNumber + " — SUCCESS");

        return List.of(debitTxn, creditTxn);
    }

    /**
     * Retrieves transaction history for an account filtered by date range (inclusive).
     */
    public List<Transaction> getTransactionHistory(String accountNumber, LocalDateTime startDate, LocalDateTime endDate) {
        Account account = getAccountOrThrow(accountNumber);
        return account.getTransactionHistory().stream()
                .filter(t -> !t.getTimestamp().isBefore(startDate) && !t.getTimestamp().isAfter(endDate))
                .collect(Collectors.toList());
    }

    /**
     * Applies monthly interest to all savings (InterestBearing) accounts.
     */
    public void applyMonthlyInterest() {
        System.out.println("\n===== APPLYING MONTHLY INTEREST =====");
        for (Account account : accounts.values()) {
            if (account instanceof InterestBearing) {
                double before = account.getBalance();
                ((InterestBearing) account).applyInterest();
                double after = account.getBalance();
                System.out.printf("  Account %s (%s): $%.2f -> $%.2f (+$%.2f interest)%n",
                        account.getAccountNumber(), account.getCustomerName(),
                        before, after, after - before);
            }
        }
        System.out.println("======================================\n");
    }

    /**
     * Generates a monthly statement for a single account.
     */
    public String generateMonthlyStatement(String accountNumber) {
        Account account = getAccountOrThrow(accountNumber);
        StringBuilder sb = new StringBuilder();

        sb.append("\n╔══════════════════════════════════════════════════════════════════════════╗\n");
        sb.append(String.format("║  MONTHLY STATEMENT — Account: %-42s║\n", accountNumber));
        sb.append(String.format("║  Customer: %-61s║\n", account.getCustomerName()));
        sb.append(String.format("║  Account Type: %-57s║\n", account.getAccountType()));
        sb.append("╠══════════════════════════════════════════════════════════════════════════╣\n");
        sb.append("║  TRANSACTIONS                                                            ║\n");
        sb.append("╠══════════════════════════════════════════════════════════════════════════╣\n");

        List<Transaction> history = account.getTransactionHistory();
        if (history.isEmpty()) {
            sb.append("║  No transactions this period.                                            ║\n");
        } else {
            for (Transaction txn : history) {
                sb.append(txn.toString()).append("\n");
            }
        }

        sb.append("╠══════════════════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║  ENDING BALANCE: $%-53.2f ║\n", account.getBalance()));
        sb.append(String.format("║  TOTAL TRANSACTIONS THIS MONTH: %-40d║\n", account.getMonthlyTransactionCount()));
        sb.append("╚══════════════════════════════════════════════════════════════════════════╝\n");

        return sb.toString();
    }

    /**
     * Resets monthly counters for all accounts (start of new billing cycle).
     */
    public void resetAllMonthlyCounters() {
        accounts.values().forEach(Account::resetMonthlyCounters);
        System.out.println(">> Monthly counters reset for all accounts.");
    }

    // --- Internal helpers ---

    private Account getAccountOrThrow(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return account;
    }

    private String generateAccountNumber() {
        accountSequence++;
        return String.format("ACC-%06d", accountSequence);
    }

    private void printTransactionResult(String operation, String accountNumber, Transaction txn) {
        if (txn.getStatus() == TransactionStatus.SUCCESS) {
            System.out.printf(">> %s $%.2f on %s — SUCCESS | Balance: $%.2f%n",
                    operation, txn.getAmount(), accountNumber, txn.getBalanceAfter());
        } else {
            System.out.printf(">> %s $%.2f on %s — FAILED: %s%n",
                    operation, txn.getAmount(), accountNumber, txn.getFailureReason());
        }
    }

    /**
     * Retrieves an account by its number (for external inspection).
     */
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
}
