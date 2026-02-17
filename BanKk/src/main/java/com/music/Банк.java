package com.music;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Класс для управления банковскими операциями.
 */
public class Банк {
    private final List<Client> clients;

    public Банк() {
        this.clients = new ArrayList<>();
    }

    public void addClient(Client client) {
        clients.add(client);
    }

    public Client findClient(String clientId) {
        return clients.stream()
                .filter(c -> c.getClientId().equals(clientId))
                .findFirst()
                .orElse(null);
    }

    public List<Account> findAccountsByType(String type) {
        List<Account> result = new ArrayList<>();
        for (Client client : clients) {
            result.addAll(client.findAccountsByType(type));
        }
        return result;
    }

    public Account findAccount(String accountNumber) {
        for (Client client : clients) {
            Account account = client.findAccount(accountNumber);
            if (account != null) return account;
        }
        return null;
    }

    public List<Account> getAllAccounts() {
        List<Account> allAccounts = new ArrayList<>();
        for (Client client : clients) {
            allAccounts.addAll(client.getAccounts());
        }
        return allAccounts;
    }

    public List<Account> sortAllAccountsByBalance() {
        return getAllAccounts().stream()
                .sorted(Comparator.comparingDouble(Account::getBalance))
                .collect(Collectors.toList());
    }

    public List<Account> sortAllAccountsByNumber() {
        return getAllAccounts().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    public double getTotalBalance() {
        return getAllAccounts().stream().mapToDouble(Account::getBalance).sum();
    }

    public double getPositiveBalanceSum() {
        return getAllAccounts().stream()
                .filter(acc -> acc.getBalance() > 0)
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public double getNegativeBalanceSum() {
        return getAllAccounts().stream()
                .filter(acc -> acc.getBalance() < 0)
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public List<Client> getClients() {
        return new ArrayList<>(clients);
    }
}


