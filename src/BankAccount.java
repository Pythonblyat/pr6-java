import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String owner;
    private double balance;
    private History history = new History();

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (!Validator.isPositive(amount)) {
            System.out.println("Невірна сума");
            return;
        }
        balance += amount;
        history.add("Поповнення " + amount);
    }

    public void withdraw(double amount) {
        if (!Validator.isPositive(amount) || amount > balance) {
            System.out.println("Невірна сума або недостатньо коштів");
            return;
        }
        balance -= amount;
        history.add("Зняття " + amount);
    }

    public History getHistory() {
        return history;
    }

    // ЗАВДАННЯ 1: внутрішній клас
    // Бачить поля зовнішнього класу (balance, owner), навіть private
    public class History {
        private List<String> records = new ArrayList<>();

        private void add(String text) {
            records.add(text + " (баланс: " + balance + ")");
        }

        public void print() {
            System.out.println("Історія рахунку власника " + owner + ":");
            for (String r : records) {
                System.out.println("  " + r);
            }
        }
    }

    // ЗАВДАННЯ 2: статичний вкладений клас
    // Утилітарний клас: не має доступу до balance та owner
    public static class Validator {
        public static boolean isPositive(double amount) {
            return amount > 0;
        }
    }
}