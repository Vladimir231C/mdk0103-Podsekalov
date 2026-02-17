package bank;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Класс для управления банковскими операциями
 */
public class Bank {
    private List<Client> clients;
    
    /**
     * Конструктор банка
     */
    public Bank() {
        this.clients = new ArrayList<>();
    }
    
    /**
     * Добавить клиента
     * @param client клиент
     */
    public void addClient(Client client) {
        clients.add(client);
    }
    
    /**
     * Найти клиента по идентификатору
     * @param clientId идентификатор клиента
     * @return клиент или null
     */
    public Client findClient(String clientId) {
        return clients.stream()
                .filter(c -> c.getClientId().equals(clientId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Найти все счета по типу
     * @param type тип счета
     * @return список счетов
     */
    public List<Account> findAccountsByType(String type) {
        List<Account> result = new ArrayList<>();
        for (Client client : clients) {
            result.addAll(client.findAccountsByType(type));
        }
        return result;
    }
    
    /**
     * Найти счет по номеру среди всех клиентов
     * @param accountNumber номер счета
     * @return счет или null
     */
    public Account findAccount(String accountNumber) {
        for (Client client : clients) {
            Account account = client.findAccount(accountNumber);
            if (account != null) {
                return account;
            }
        }
        return null;
    }
    
    /**
     * Получить все счета всех клиентов
     * @return список всех счетов
     */
    public List<Account> getAllAccounts() {
        List<Account> allAccounts = new ArrayList<>();
        for (Client client : clients) {
            allAccounts.addAll(client.getAccounts());
        }
        return allAccounts;
    }
    
    /**
     * Сортировать все счета по балансу
     * @return отсортированный список счетов
     */
    public List<Account> sortAllAccountsByBalance() {
        return getAllAccounts().stream()
                .sorted(Comparator.comparingDouble(Account::getBalance))
                .collect(Collectors.toList());
    }
    
    /**
     * Сортировать все счета по номеру
     * @return отсортированный список счетов
     */
    public List<Account> sortAllAccountsByNumber() {
        return getAllAccounts().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }
    
    /**
     * Вычислить общую сумму по всем счетам всех клиентов
     * @return общая сумма
     */
    public double getTotalBalance() {
        return getAllAccounts().stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }
    
    /**
     * Вычислить сумму по счетам с положительным балансом
     * @return сумма положительных балансов
     */
    public double getPositiveBalanceSum() {
        return getAllAccounts().stream()
                .filter(acc -> acc.getBalance() > 0)
                .mapToDouble(Account::getBalance)
                .sum();
    }
    
    /**
     * Вычислить сумму по счетам с отрицательным балансом
     * @return сумма отрицательных балансов
     */
    public double getNegativeBalanceSum() {
        return getAllAccounts().stream()
                .filter(acc -> acc.getBalance() < 0)
                .mapToDouble(Account::getBalance)
                .sum();
    }
    
    /**
     * Получить список всех клиентов
     * @return список клиентов
     */
    public List<Client> getClients() {
        return new ArrayList<>(clients);
    }
}

