package com.bank.model;


public class CheckingAccount extends Account {

    private static final int FREE_TRANSACTIONS_PER_MONTH = 10;
    private static final double TRANSACTION_FEE = 2.50;

    public CheckingAccount(String accountNumber, String customerName, double initialDeposit) {
        super(accountNumber, customerName, AccountType.CHECKING, initialDeposit);
    }

    @Override
    protected String validateWithdrawal(double amount) {
        double fee = getTransactionFee();
        if (amount + fee > getBalance()) {
            return "Insufficient funds" + (fee > 0 ? " (including $" + String.format("%.2f", fee) + " transaction fee)" : "");
        }
        return null;
    }

    @Override
    protected double getTransactionFee() {
        // Fee applies after exceeding the free transaction threshold
        return getMonthlyTransactionCount() >= FREE_TRANSACTIONS_PER_MONTH ? TRANSACTION_FEE : 0.0;
    }
}
