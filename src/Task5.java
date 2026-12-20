import java.util.Scanner;

public class Task5 {
    static class BankAccount {
        int accountNumber;
        int balance;

        BankAccount(int accountNumber, int balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        void deposit(int amount) {
            balance += amount;
        }

        void withdraw(int amount) {
            if (amount <= balance) {
                balance -= amount;
            }
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int initialBalance = in.nextInt();
        BankAccount account = new BankAccount(0, initialBalance);

        while (in.hasNext()) {
            String operation = in.next();

            if (!in.hasNextInt()) {
                break;
            }

            int amount = in.nextInt();

            if (operation.equalsIgnoreCase("deposit")) {
                account.deposit(amount);
            } else if (operation.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
    }
}
