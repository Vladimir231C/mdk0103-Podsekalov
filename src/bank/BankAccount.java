package bank;

/**
 * Конкретная реализация банковского счета
 */
public class BankAccount extends AbstractAccount {
    
    /**
     * Конструктор банковского счета
     * @param accountNumber номер счета
     * @param balance начальный баланс
     * @param type тип счета
     */
    public BankAccount(String accountNumber, double balance, String type) {
        super(accountNumber, balance, type);
    }
    
    /**
     * Конструктор банковского счета с балансом по умолчанию
     * @param accountNumber номер счета
     * @param type тип счета
     */
    public BankAccount(String accountNumber, String type) {
        this(accountNumber, 0.0, type);
    }
    
    /**
     * Пополнить счет
     * @param amount сумма пополнения
     * @return true если операция успешна
     */
    public boolean deposit(double amount) {
        if (blocked) {
            return false;
        }
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
    
    /**
     * Снять средства со счета
     * @param amount сумма снятия
     * @return true если операция успешна
     */
    public boolean withdraw(double amount) {
        if (blocked) {
            return false;
        }
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return String.format("BankAccount{number='%s', balance=%.2f, type='%s', blocked=%s}", 
                accountNumber, balance, type, blocked);
    }
}

