package bank;

/**
 * Абстрактный класс для банковского счета
 * Реализует базовую функциональность счета
 */
public abstract class AbstractAccount implements Account {
    protected String accountNumber;
    protected double balance;
    protected boolean blocked;
    protected String type;
    
    /**
     * Конструктор абстрактного счета
     * @param accountNumber номер счета
     * @param balance начальный баланс
     * @param type тип счета
     */
    public AbstractAccount(String accountNumber, double balance, String type) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.type = type;
        this.blocked = false;
    }
    
    @Override
    public String getAccountNumber() {
        return accountNumber;
    }
    
    @Override
    public double getBalance() {
        return balance;
    }
    
    @Override
    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    @Override
    public boolean isBlocked() {
        return blocked;
    }
    
    @Override
    public void block() {
        this.blocked = true;
    }
    
    @Override
    public void unblock() {
        this.blocked = false;
    }
    
    @Override
    public String getType() {
        return type;
    }
    
    @Override
    public void setType(String type) {
        this.type = type;
    }
    
    @Override
    public String toString() {
        return String.format("Account{number='%s', balance=%.2f, type='%s', blocked=%s}", 
                accountNumber, balance, type, blocked);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        AbstractAccount that = (AbstractAccount) obj;
        return accountNumber != null ? accountNumber.equals(that.accountNumber) : that.accountNumber == null;
    }
    
    @Override
    public int hashCode() {
        return accountNumber != null ? accountNumber.hashCode() : 0;
    }
}

