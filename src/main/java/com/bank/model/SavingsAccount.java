package com.bank.model;

import com.bank.service.InterestBearing;

public class SavingsAccount extends Account implements InterestBearing {

    private static final double MINIMUM_BALANCE = 100.00;
    private static final double MONTHLY_INTEREST_RATE = 0.02;
    private static final int MAX_WITHDRAWALS_PER_MONTH = 5;

    public SavingsAccount(String accountNumber, String customerName, double initialDeposit) {
        super(accountNumber, customerName, AccountType.SAVINGS, initialDeposit);
    }

    @Override
    protected String validateWithdrawal(double amount) {
        if (getMonthlyWithdrawalCount() >= MAX_WITHDRAWALS_PER_MONTH) {
            return "Maximum withdrawals per month (" + MAX_WITHDRAWALS_PER_MONTH + ") exceeded";
        }
        double balanceAfterWithdrawal = getBalance() - amount;
        if (balanceAfterWithdrawal < MINIMUM_BALANCE) {
            return "Withdrawal would bring balance ($" + String.format("%.2f", balanceAfterWithdrawal)
                    + ") below minimum required ($" + String.format("%.2f", MINIMUM_BALANCE) + ")";
        }
        return null;
    }

    @Override
    protected double getTransactionFee() {
        return 0.0;
    }

    @Override
    public double getMonthlyInterestRate() {
        return MONTHLY_INTEREST_RATE;
    }

    @Override
    public void applyInterest() {
        double interest = getBalance() * MONTHLY_INTEREST_RATE;
        if (interest > 0) {
            double before = getBalance();
            setBalance(before + interest);
            incrementMonthlyTransactionCount();
            createSuccessTransaction(TransactionType.DEPOSIT, interest, before, getBalance());
        }
    }
}
