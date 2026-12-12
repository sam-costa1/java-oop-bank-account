package com.samcosta.bank;

public class SavingsAccount extends Account {

    public static final double MIN_BALANCE = 100.0;

    private final double interestRate;

    public SavingsAccount(String owner, double openingBalance, double interestRate) {
        super(owner, openingBalance);
        this.interestRate = interestRate;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    protected double getAvailableFunds() {
        return getBalance() - MIN_BALANCE;
    }

    public void applyMonthlyInterest() {
        double interest = getBalance() * interestRate / 12;
        addInterest(Math.round(interest * 100) / 100.0);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | rate: %.1f%%", interestRate * 100);
    }
}
