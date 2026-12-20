import java.util.Scanner;

public class task5 {
    static class BankAccount {
        String accountNumber;
        int balance;

        BankAccount(String accountNumber, int balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        void deposit(int amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        void withdraw(int amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int initialBalance = sc.nextInt();
        BankAccount account = new BankAccount("DEFAULT", initialBalance);

        while (sc.hasNext()) {
            String op = sc.next();
            if (!sc.hasNextInt()) break;
            int amount = sc.nextInt();

            if (op.equalsIgnoreCase("deposit")) {
                account.deposit(amount);
            } else if (op.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
    }
}