// Інтерфейс з одним методом
interface AmountFilter {
    boolean accept(double amount);
}

public class Main {
    public static void main(String[] args) {

        // Завдання 2: статичний клас без створення BankAccount
        System.out.println("Сума -5 коректна? " + BankAccount.Validator.isPositive(-5));

        // Завдання 1: внутрішній клас
        BankAccount acc = new BankAccount("Іван", 500);
        acc.deposit(1500);
        acc.withdraw(200);
        acc.deposit(2500);
        acc.getHistory().print();

        // Завдання 3: анонімний клас
        AmountFilter anon = new AmountFilter() {
            @Override
            public boolean accept(double amount) {
                return amount >= 1000;
            }
        };

        // Те саме лямбдою
        AmountFilter lambda = amount -> amount >= 1000;

        double[] amounts = {1500, 200, 2500};
        for (double a : amounts) {
            System.out.println(a + " -> анонімний: " + anon.accept(a)
                    + ", лямбда: " + lambda.accept(a));
        }

        // Різниця: анонімний клас має власний .class-файл
        System.out.println("Клас анонімного: " + anon.getClass().getName()); // Main$1
        System.out.println("Анонімний клас? " + anon.getClass().isAnonymousClass()); // true
        System.out.println("Лямбда анонімний клас? " + lambda.getClass().isAnonymousClass()); // false
    }
}