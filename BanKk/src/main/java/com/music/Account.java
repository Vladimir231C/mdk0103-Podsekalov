package com.music;

/**
 * Интерфейс для банковского счета.
 */
public interface Account {
    String getAccountNumber();

    double getBalance();

    void setBalance(double balance);

    boolean isBlocked();

    void block();

    void unblock();

    String getType();

    void setType(String type);
}



