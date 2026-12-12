package com.samcosta.bank;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to " + Account.BANK_NAME);
        System.out.println();

        SavingsAccount savings = new SavingsAccount("Sam", 500, 0.03);
        CheckingAccount checking = new CheckingAccount("Sam", 200, 150);
        CheckingAccount basic = new CheckingAccount("Alex");

        List<Account> accounts = new ArrayList<>();
        accounts.add(savings);
        accounts.add(checking);
        accounts.add(basic);

        savings.deposit(250);
        savings.deposit(100, "Birthday gift");
        savings.applyMonthlyInterest();
        checking.deposit(50);
        basic.deposit(75, "Paycheck");

        tryWithdraw(savings, 600);
        tryWithdraw(savings, 1000);
        tryWithdraw(checking, 300);
        tryWithdraw(basic, 100);

        try {
            basic.deposit(-20);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid deposit: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Accounts opened: " + Account.getAccountsOpened());
        for (Account account : accounts) {
            System.out.println(account);
        }

        System.out.println();
        System.out.println("Statement for " + savings.getAccountType() + " #" + savings.getAccountNumber());
        for (Transaction transaction : savings.getTransactions()) {
            System.out.println("  " + transaction);
        }
    }

    private static void tryWithdraw(Transactable account, double amount) {
        try {
            account.withdraw(amount);
            System.out.println("Withdrew " + amount + " from " + account);
        } catch (InsufficientFundsException e) {
            System.out.println("Declined: " + e.getMessage());
        } finally {
            System.out.println("  -> withdrawal attempt finished");
        }
    }
}
