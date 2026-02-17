package com.music;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Класс для представления клиента банка.
 */
public class Client {
    private String name;
    private String clientId;
    private final List<Account> accounts;

    public Client(String name, String clientId) {
        this.name = name;
        this.clientId = clientId;
        this.accounts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public boolean removeAccount(String accountNumber) {
        return accounts.removeIf(acc -> acc.getAccountNumber().equals(accountNumber));
    }

    public List<Account> getAccounts() {
        return new ArrayList<>(accounts);
    }

    public Account findAccount(String accountNumber) {
        return accounts.stream()
                .filter(acc -> acc.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElse(null);
    }

    public List<Account> findAccountsByType(String type) {
        List<Account> result = new ArrayList<>();
        for (Account account : accounts) {
            if (account.getType().equalsIgnoreCase(type)) {
                result.add(account);
            }
        }
        return result;
    }

    public void sortAccountsByBalance() {
        accounts.sort(Comparator.comparingDouble(Account::getBalance));
    }

    public void sortAccountsByNumber() {
        accounts.sort(Comparator.comparing(Account::getAccountNumber));
    }

    public void sortAccountsByType() {
        accounts.sort(Comparator.comparing(Account::getType));
    }

    public double getTotalBalance() {
        return accounts.stream().mapToDouble(Account::getBalance).sum();
    }

    public double getPositiveBalanceSum() {
        return accounts.stream()
                .filter(acc -> acc.getBalance() > 0)
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public double getNegativeBalanceSum() {
        return accounts.stream()
                .filter(acc -> acc.getBalance() < 0)
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public int getAccountCount() {
        return accounts.size();
    }

    @Override
    public String toString() {
        return String.format(
                "Client{name='%s', clientId='%s', accountCount=%d}",
                name, clientId, accounts.size()
        );
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client client = (Client) obj;
        return clientId != null ? clientId.equals(client.clientId) : client.clientId == null;
    }

    @Override
    public int hashCode() {
        return clientId != null ? clientId.hashCode() : 0;
    }
}



