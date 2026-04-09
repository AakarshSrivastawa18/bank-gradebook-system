package com.bank;

import com.bank.model.Account;
import com.bank.model.AccountType;
import com.bank.model.Transaction;
import com.bank.service.Bank;

import java.time.LocalDateTime;
import java.util.List;


public class BankDemo {

    public static void main(String[] args) {
        Bank bank = new Bank();

        System.out.println("==========================================================");
        System.out.println("     BANK ACCOUNT MANAGEMENT SYSTEM — DEMONSTRATION");
        System.out.println("==========================================================\n");

        // ---------------------------------------------------------------
        // 1. OPEN ACCOUNTS
        // ---------------------------------------------------------------
        System.out.println("--- OPENING ACCOUNTS ---\n");

        Account checking1 = bank.openAccount("Aakarsh", AccountType.CHECKING, 500.00);   // ACC-000001
        Account checking2 = bank.openAccount("Srivastawa", AccountType.CHECKING, 1000.00);       // ACC-000002
        Account savings1  = bank.openAccount("Amit", AccountType.SAVINGS, 5000.00);    // ACC-000003
        Account savings2  = bank.openAccount("Mona", AccountType.SAVINGS, 200.00);         // ACC-000004

        String acc1 = checking1.getAccountNumber();
        String acc2 = checking2.getAccountNumber();
        String acc3 = savings1.getAccountNumber();
        String acc4 = savings2.getAccountNumber();

        // Demonstrate failed account opening (savings below minimum)
        System.out.println();
        try {
            bank.openAccount("Eve Error", AccountType.SAVINGS, 50.00);
        } catch (IllegalArgumentException e) {
            System.out.println(">> FAILED to open savings account for Eve Error: " + e.getMessage());
        }

        // ---------------------------------------------------------------
        // 2. DEPOSITS (Transactions 1–4)
        // ---------------------------------------------------------------
        System.out.println("\n--- DEPOSITS ---\n");

        bank.deposit(acc1, 250.00);   // Txn 1: Aakarsh +250
        bank.deposit(acc2, 500.00);   // Txn 2: Srivastawa +500
        bank.deposit(acc3, 1000.00);  // Txn 3: Amit +1000
        bank.deposit(acc4, 300.00);   // Txn 4: Mona +300

        // Failed deposit: negative amount
        bank.deposit(acc1, -50.00);   // Txn 5: FAIL

        // ---------------------------------------------------------------
        // 3. WITHDRAWALS (Transactions 6–10)
        // ---------------------------------------------------------------
        System.out.println("\n--- WITHDRAWALS ---\n");

        bank.withdraw(acc1, 100.00);  // Txn 6: Aakarsh -100 (SUCCESS)
        bank.withdraw(acc2, 200.00);  // Txn 7: Srivastawa -200 (SUCCESS)
        bank.withdraw(acc3, 500.00);  // Txn 8: Amit -500 (SUCCESS)

        // Failed: savings minimum balance violation
        bank.withdraw(acc4, 450.00);  // Txn 9: FAIL — would bring Mona below $100

        // Failed: insufficient funds
        bank.withdraw(acc1, 9999.00); // Txn 10: FAIL — Aakarsh doesn't have enough

        // ---------------------------------------------------------------
        // 4. TRANSFERS (Transactions 11–14)
        // ---------------------------------------------------------------
        System.out.println("\n--- TRANSFERS ---\n");

        bank.transfer(acc1, acc2, 100.00);  // Txn 11-12: Aakarsh -> Srivastawa $100
        bank.transfer(acc2, acc3, 250.00);  // Txn 13-14: Srivastawa -> Amit $250

        // Failed transfer: insufficient funds
        bank.transfer(acc1, acc3, 50000.00); // Txn 15: FAIL

        // Failed transfer: savings source below minimum
        bank.transfer(acc4, acc1, 450.00);   // Txn 16: FAIL — Mona savings below $100

        // ---------------------------------------------------------------
        // 5. CHECKING FEE DEMONSTRATION — 10 free, then $2.50/txn
        // ---------------------------------------------------------------
        System.out.println("\n--- CHECKING ACCOUNT FEE DEMO (Srivastawa's Account) ---\n");

        // Srivastawa already has 3 transactions (deposit, withdrawal, transfer-in).
        // Let's push him over 10 with small deposits.
        for (int i = 1; i <= 8; i++) {
            bank.deposit(acc2, 10.00);  // Txns 17-24: small deposits
        }

        // Srivastawa now has 11 transactions — next withdrawal should incur $2.50 fee
        System.out.println("\n  (Srivastawa now has " + bank.getAccount(acc2).getMonthlyTransactionCount()
                + " monthly transactions — next should include fee)");
        bank.withdraw(acc2, 20.00);   // Txn 25: $20 + $2.50 fee

        // ---------------------------------------------------------------
        // 6. SAVINGS WITHDRAWAL LIMIT DEMO — max 5/month
        // ---------------------------------------------------------------
        System.out.println("\n--- SAVINGS WITHDRAWAL LIMIT DEMO (Amit's Account) ---\n");

        // Amit has 1 withdrawal so far. Do 4 more to hit the 5-limit.
        bank.withdraw(acc3, 50.00);   // Txn 26: withdrawal 2
        bank.withdraw(acc3, 50.00);   // Txn 27: withdrawal 3
        bank.withdraw(acc3, 50.00);   // Txn 28: withdrawal 4
        bank.withdraw(acc3, 50.00);   // Txn 29: withdrawal 5

        // This should fail — 6th withdrawal
        bank.withdraw(acc3, 10.00);   // Txn 30: FAIL — exceeded limit

        // ---------------------------------------------------------------
        // 7. APPLY MONTHLY INTEREST (Savings only)
        // ---------------------------------------------------------------
        bank.applyMonthlyInterest();  // Txn 31-32: interest on savings accounts

        // ---------------------------------------------------------------
        // 8. TRANSACTION HISTORY QUERY
        // ---------------------------------------------------------------
        System.out.println("--- TRANSACTION HISTORY (Aakarsh, last 24 hours) ---\n");

        LocalDateTime dayAgo = LocalDateTime.now().minusDays(1);
        LocalDateTime now = LocalDateTime.now();
        List<Transaction> AakarshHistory = bank.getTransactionHistory(acc1, dayAgo, now);
        for (Transaction t : AakarshHistory) {
            System.out.println(t);
        }

        // ---------------------------------------------------------------
        // 9. GENERATE MONTHLY STATEMENTS
        // ---------------------------------------------------------------
        System.out.println("\n--- MONTHLY STATEMENTS ---");

        System.out.println(bank.generateMonthlyStatement(acc1));
        System.out.println(bank.generateMonthlyStatement(acc2));
        System.out.println(bank.generateMonthlyStatement(acc3));
        System.out.println(bank.generateMonthlyStatement(acc4));

        // ---------------------------------------------------------------
        // 10. CLOSE ACCOUNT DEMO
        // ---------------------------------------------------------------
        System.out.println("--- CLOSE ACCOUNT DEMO ---\n");

        // Attempt to close Aakarsh's account (non-zero balance — should fail)
        bank.closeAccount(acc1);

        // Withdraw remaining balance from Aakarsh, then close
        double AakarshBalance = bank.getAccount(acc1).getBalance();
        bank.withdraw(acc1, AakarshBalance);
        bank.closeAccount(acc1);

        System.out.println("\n==========================================================");
        System.out.println("     DEMONSTRATION COMPLETE");
        System.out.println("==========================================================");
    }
}
