package bank;

/**
 * Интерфейс для банковского счета
 */
public interface Account {
    /**
     * Получить номер счета
     * @return номер счета
     */
    String getAccountNumber();
    
    /**
     * Получить баланс счета
     * @return баланс
     */
    double getBalance();
    
    /**
     * Установить баланс счета
     * @param balance новый баланс
     */
    void setBalance(double balance);
    
    /**
     * Проверить, заблокирован ли счет
     * @return true если счет заблокирован
     */
    boolean isBlocked();
    
    /**
     * Заблокировать счет
     */
    void block();
    
    /**
     * Разблокировать счет
     */
    void unblock();
    
    /**
     * Получить тип счета
     * @return тип счета
     */
    String getType();
    
    /**
     * Установить тип счета
     * @param type тип счета
     */
    void setType(String type);
}

