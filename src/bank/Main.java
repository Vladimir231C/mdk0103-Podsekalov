package bank;

import java.util.List;
import java.util.Scanner;

/**
 * Главный класс консольного приложения для управления банковскими счетами
 */
public class Main {
    private static Bank bank = new Bank();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Система управления банковскими счетами ===");
        
        // Добавляем тестовые данные
        initializeTestData();
        
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Выберите действие: ");
            
            switch (choice) {
                case 1:
                    addClient();
                    break;
                case 2:
                    addAccountToClient();
                    break;
                case 3:
                    blockUnblockAccount();
                    break;
                case 4:
                    searchAccounts();
                    break;
                case 5:
                    sortAccounts();
                    break;
                case 6:
                    calculateBalances();
                    break;
                case 7:
                    displayAllClients();
                    break;
                case 8:
                    displayClientAccounts();
                    break;
                case 0:
                    running = false;
                    System.out.println("Выход из программы...");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
        
        scanner.close();
    }
    
    private static void printMenu() {
        System.out.println("\n--- Меню ---");
        System.out.println("1. Добавить клиента");
        System.out.println("2. Добавить счет клиенту");
        System.out.println("3. Заблокировать/разблокировать счет");
        System.out.println("4. Поиск счетов");
        System.out.println("5. Сортировка счетов");
        System.out.println("6. Вычисление сумм по счетам");
        System.out.println("7. Показать всех клиентов");
        System.out.println("8. Показать счета клиента");
        System.out.println("0. Выход");
    }
    
    private static void initializeTestData() {
        Client client1 = new Client("Иван Иванов", "CL001");
        client1.addAccount(new BankAccount("ACC001", 5000.0, "Текущий"));
        client1.addAccount(new BankAccount("ACC002", -1000.0, "Кредитный"));
        client1.addAccount(new BankAccount("ACC003", 2000.0, "Сберегательный"));
        
        Client client2 = new Client("Мария Петрова", "CL002");
        client2.addAccount(new BankAccount("ACC004", 3000.0, "Текущий"));
        client2.addAccount(new BankAccount("ACC005", -500.0, "Кредитный"));
        
        bank.addClient(client1);
        bank.addClient(client2);
        
        System.out.println("Тестовые данные загружены.");
    }
    
    private static void addClient() {
        System.out.println("\n--- Добавление клиента ---");
        String name = getStringInput("Введите имя клиента: ");
        String clientId = getStringInput("Введите ID клиента: ");
        
        if (bank.findClient(clientId) != null) {
            System.out.println("Клиент с таким ID уже существует!");
            return;
        }
        
        Client client = new Client(name, clientId);
        bank.addClient(client);
        System.out.println("Клиент успешно добавлен: " + client);
    }
    
    private static void addAccountToClient() {
        System.out.println("\n--- Добавление счета ---");
        String clientId = getStringInput("Введите ID клиента: ");
        Client client = bank.findClient(clientId);
        
        if (client == null) {
            System.out.println("Клиент не найден!");
            return;
        }
        
        String accountNumber = getStringInput("Введите номер счета: ");
        if (bank.findAccount(accountNumber) != null) {
            System.out.println("Счет с таким номером уже существует!");
            return;
        }
        
        double balance = getDoubleInput("Введите начальный баланс: ");
        String type = getStringInput("Введите тип счета: ");
        
        Account account = new BankAccount(accountNumber, balance, type);
        client.addAccount(account);
        System.out.println("Счет успешно добавлен: " + account);
    }
    
    private static void blockUnblockAccount() {
        System.out.println("\n--- Блокировка/разблокировка счета ---");
        String accountNumber = getStringInput("Введите номер счета: ");
        Account account = bank.findAccount(accountNumber);
        
        if (account == null) {
            System.out.println("Счет не найден!");
            return;
        }
        
        System.out.println("Текущее состояние: " + (account.isBlocked() ? "заблокирован" : "разблокирован"));
        System.out.println("1. Заблокировать");
        System.out.println("2. Разблокировать");
        int choice = getIntInput("Выберите действие: ");
        
        if (choice == 1) {
            account.block();
            System.out.println("Счет заблокирован.");
        } else if (choice == 2) {
            account.unblock();
            System.out.println("Счет разблокирован.");
        } else {
            System.out.println("Неверный выбор.");
        }
    }
    
    private static void searchAccounts() {
        System.out.println("\n--- Поиск счетов ---");
        System.out.println("1. По номеру счета");
        System.out.println("2. По типу счета");
        int choice = getIntInput("Выберите тип поиска: ");
        
        if (choice == 1) {
            String accountNumber = getStringInput("Введите номер счета: ");
            Account account = bank.findAccount(accountNumber);
            if (account != null) {
                System.out.println("Найден счет: " + account);
            } else {
                System.out.println("Счет не найден.");
            }
        } else if (choice == 2) {
            String type = getStringInput("Введите тип счета: ");
            List<Account> accounts = bank.findAccountsByType(type);
            if (accounts.isEmpty()) {
                System.out.println("Счета не найдены.");
            } else {
                System.out.println("Найдено счетов: " + accounts.size());
                accounts.forEach(acc -> System.out.println("  " + acc));
            }
        }
    }
    
    private static void sortAccounts() {
        System.out.println("\n--- Сортировка счетов ---");
        System.out.println("1. По балансу");
        System.out.println("2. По номеру счета");
        System.out.println("3. По типу счета (для конкретного клиента)");
        int choice = getIntInput("Выберите тип сортировки: ");
        
        if (choice == 1) {
            List<Account> sorted = bank.sortAllAccountsByBalance();
            System.out.println("Счета, отсортированные по балансу:");
            sorted.forEach(acc -> System.out.println("  " + acc));
        } else if (choice == 2) {
            List<Account> sorted = bank.sortAllAccountsByNumber();
            System.out.println("Счета, отсортированные по номеру:");
            sorted.forEach(acc -> System.out.println("  " + acc));
        } else if (choice == 3) {
            String clientId = getStringInput("Введите ID клиента: ");
            Client client = bank.findClient(clientId);
            if (client == null) {
                System.out.println("Клиент не найден!");
                return;
            }
            System.out.println("1. По балансу");
            System.out.println("2. По номеру");
            System.out.println("3. По типу");
            int sortChoice = getIntInput("Выберите тип сортировки: ");
            
            if (sortChoice == 1) {
                client.sortAccountsByBalance();
            } else if (sortChoice == 2) {
                client.sortAccountsByNumber();
            } else if (sortChoice == 3) {
                client.sortAccountsByType();
            }
            
            System.out.println("Счета клиента " + client.getName() + ":");
            client.getAccounts().forEach(acc -> System.out.println("  " + acc));
        }
    }
    
    private static void calculateBalances() {
        System.out.println("\n--- Вычисление сумм по счетам ---");
        System.out.println("1. Общая сумма по всем счетам");
        System.out.println("2. Сумма по счетам с положительным балансом");
        System.out.println("3. Сумма по счетам с отрицательным балансом");
        System.out.println("4. Все суммы (для конкретного клиента)");
        int choice = getIntInput("Выберите действие: ");
        
        if (choice == 1) {
            double total = bank.getTotalBalance();
            System.out.printf("Общая сумма по всем счетам: %.2f\n", total);
        } else if (choice == 2) {
            double positive = bank.getPositiveBalanceSum();
            System.out.printf("Сумма по счетам с положительным балансом: %.2f\n", positive);
        } else if (choice == 3) {
            double negative = bank.getNegativeBalanceSum();
            System.out.printf("Сумма по счетам с отрицательным балансом: %.2f\n", negative);
        } else if (choice == 4) {
            String clientId = getStringInput("Введите ID клиента: ");
            Client client = bank.findClient(clientId);
            if (client == null) {
                System.out.println("Клиент не найден!");
                return;
            }
            System.out.println("\nСуммы по счетам клиента " + client.getName() + ":");
            System.out.printf("  Общая сумма: %.2f\n", client.getTotalBalance());
            System.out.printf("  Сумма положительных балансов: %.2f\n", client.getPositiveBalanceSum());
            System.out.printf("  Сумма отрицательных балансов: %.2f\n", client.getNegativeBalanceSum());
        }
    }
    
    private static void displayAllClients() {
        System.out.println("\n--- Список всех клиентов ---");
        List<Client> clients = bank.getClients();
        if (clients.isEmpty()) {
            System.out.println("Клиенты не найдены.");
        } else {
            clients.forEach(client -> System.out.println("  " + client));
        }
    }
    
    private static void displayClientAccounts() {
        System.out.println("\n--- Счета клиента ---");
        String clientId = getStringInput("Введите ID клиента: ");
        Client client = bank.findClient(clientId);
        
        if (client == null) {
            System.out.println("Клиент не найден!");
            return;
        }
        
        System.out.println("Клиент: " + client.getName());
        List<Account> accounts = client.getAccounts();
        if (accounts.isEmpty()) {
            System.out.println("У клиента нет счетов.");
        } else {
            System.out.println("Счета:");
            accounts.forEach(acc -> System.out.println("  " + acc));
        }
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine());
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}

