package bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Класс для представления клиента банка
 */
public class Client {
    private String name;
    private String clientId;
    private List<Account> accounts;
    
    /**
     * Конструктор клиента
     * @param name имя клиента
     * @param clientId идентификатор клиента
     */
    public Client(String name, String clientId) {
        this.name = name;
        this.clientId = clientId;
        this.accounts = new ArrayList<>();
    }
    
    /**
     * Получить имя клиента
     * @return имя
     */
    public String getName() {
        return name;
    }
    
    /**
     * Установить имя клиента
     * @param name имя
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Получить идентификатор клиента
     * @return идентификатор
     */
    public String getClientId() {
        return clientId;
    }
    
    /**
     * Установить идентификатор клиента
     * @param clientId идентификатор
     */
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
    
    /**
     * Добавить счет клиенту
     * @param account счет
     */
    public void addAccount(Account account) {
        accounts.add(account);
    }
    
    /**
     * Удалить счет
     * @param accountNumber номер счета
     * @return true если счет удален
     */
    public boolean removeAccount(String accountNumber) {
        return accounts.removeIf(acc -> acc.getAccountNumber().equals(accountNumber));
    }
    
    /**
     * Получить все счета клиента
     * @return список счетов
     */
    public List<Account> getAccounts() {
        return new ArrayList<>(accounts);
    }
    
    /**
     * Найти счет по номеру
     * @param accountNumber номер счета
     * @return счет или null
     */
    public Account findAccount(String accountNumber) {
        return accounts.stream()
                .filter(acc -> acc.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Найти счета по типу
     * @param type тип счета
     * @return список счетов
     */
    public List<Account> findAccountsByType(String type) {
        List<Account> result = new ArrayList<>();
        for (Account account : accounts) {
            if (account.getType().equalsIgnoreCase(type)) {
                result.add(account);
            }
        }
        return result;
    }
    
    /**
     * Сортировать счета по балансу (по возрастанию)
     */
    public void sortAccountsByBalance() {
        accounts.sort(Comparator.comparingDouble(Account::getBalance));
    }
    
    /**
     * Сортировать счета по номеру
     */
    public void sortAccountsByNumber() {
        accounts.sort(Comparator.comparing(Account::getAccountNumber));
    }
    
    /**
     * Сортировать счета по типу
     */
    public void sortAccountsByType() {
        accounts.sort(Comparator.comparing(Account::getType));
    }
    
    /**
     * Вычислить общую сумму по всем счетам
     * @return общая сумма
     */
    public double getTotalBalance() {
        return accounts.stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }
    
    /**
     * Вычислить сумму по счетам с положительным балансом
     * @return сумма положительных балансов
     */
    public double getPositiveBalanceSum() {
        return accounts.stream()
                .filter(acc -> acc.getBalance() > 0)
                .mapToDouble(Account::getBalance)
                .sum();
    }
    
    /**
     * Вычислить сумму по счетам с отрицательным балансом
     * @return сумма отрицательных балансов
     */
    public double getNegativeBalanceSum() {
        return accounts.stream()
                .filter(acc -> acc.getBalance() < 0)
                .mapToDouble(Account::getBalance)
                .sum();
    }
    
    /**
     * Получить количество счетов
     * @return количество счетов
     */
    public int getAccountCount() {
        return accounts.size();
    }
    
    @Override
    public String toString() {
        return String.format("Client{name='%s', clientId='%s', accountCount=%d}", 
                name, clientId, accounts.size());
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

