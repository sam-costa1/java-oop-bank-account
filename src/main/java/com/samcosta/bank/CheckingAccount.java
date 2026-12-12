package com.samcosta.bank;

public class CheckingAccount extends Account {

    private final double overdraftLimit;

    public CheckingAccount(String owner, double openingBalance, double overdraftLimit) {
        super(owner, openingBalance);
        this.overdraftLimit = overdraftLimit;
    }

    public CheckingAccount(String owner) {
        this(owner, 0, 0);
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }

    @Override
    protected double getAvailableFunds() {
        return getBalance() + overdraftLimit;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | overdraft: %.2f", overdraftLimit);
    }
}
