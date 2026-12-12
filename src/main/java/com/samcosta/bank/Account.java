package com.samcosta.bank;

import java.util.ArrayList;
import java.util.List;

public abstract class Account implements Transactable {

    public static final String BANK_NAME = "Java Course Bank";

    private static int nextAccountNumber = 1001;

    private final int accountNumber;
    private final String owner;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    protected Account(String owner) {
        this(owner, 0);
    }

    protected Account(String owner, double openingBalance) {
        this.accountNumber = nextAccountNumber++;
        this.owner = owner;
        if (openingBalance > 0) {
            deposit(openingBalance, "Opening balance");
        }
    }

    public abstract String getAccountType();

    @Override
    public void deposit(double amount) {
        deposit(amount, "Deposit");
    }

    public void deposit(double amount, String description) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, description));
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > getAvailableFunds()) {
            throw new InsufficientFundsException(
                    "Cannot withdraw " + amount + " from account " + accountNumber
                            + ". Available: " + getAvailableFunds());
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, "Withdrawal"));
    }

    protected double getAvailableFunds() {
        return balance;
    }

    protected void addInterest(double amount) {
        balance += amount;
        transactions.add(new Transaction("INTEREST", amount, "Monthly interest"));
    }

    public static int getAccountsOpened() {
        return nextAccountNumber - 1001;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    @Override
    public String toString() {
        return String.format("%s #%d (%s) balance: %.2f", getAccountType(), accountNumber, owner, balance);
    }
}
