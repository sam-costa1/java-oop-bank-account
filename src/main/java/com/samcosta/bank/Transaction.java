package com.samcosta.bank;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Transaction {

    private static final SimpleDateFormat FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private final String type;
    private final double amount;
    private final String description;
    private final Date date;

    public Transaction(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.date = new Date();
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format("%s  %-10s %10.2f  %s", FORMAT.format(date), type, amount, description);
    }
}
