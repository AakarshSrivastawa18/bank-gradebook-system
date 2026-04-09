package com.bank.service;

/**
 * Interface Segregation Principle: only accounts that earn interest implement this.
 * Keeps non-interest-bearing accounts (e.g., Checking) free from irrelevant methods.
 */
public interface InterestBearing {

    /**
     * @return the monthly interest rate (e.g. 0.02 for 2%)
     */
    double getMonthlyInterestRate();

    /**
     * Applies monthly interest to the account balance and records the transaction.
     */
    void applyInterest();
}
