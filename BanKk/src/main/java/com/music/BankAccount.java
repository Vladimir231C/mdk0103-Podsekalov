package com.music;

/**
 * Конкретная реализация банковского счета.
 */
public class BankAccount extends AbstractAccount {

    public BankAccount(String accountNumber, double balance, String type) {
        super(accountNumber, balance, type);
    }

    public BankAccount(String accountNumber, String type) {
        this(accountNumber, 0.0, type);
    }

    public boolean deposit(double amount) {
        if (blocked) return false;
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (blocked) return false;
        if (amount <= 0) return false;
        if (balance < amount) return false;
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format(
                "BankAccount{number='%s', balance=%.2f, type='%s', blocked=%s}",
                accountNumber, balance, type, blocked
        );
    }
}



