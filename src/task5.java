import java.util.ArrayList;
import java.util.Scanner;

public class task5 {

    static class BankAccount {
        private final String accountNumber;
        private int balance;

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

        int getBalance() {
            return balance;
        }
    }

    static class Operation {
        String type;
        int amount;

        Operation(String type, int amount) {
            this.type = type;
            this.amount = amount;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int initialBalance = scanner.nextInt();
        ArrayList<BankAccount> accounts = new ArrayList<>();
        accounts.add(new BankAccount("ACC-1", initialBalance));

        ArrayList<Operation> operations = new ArrayList<>();
        while (scanner.hasNext()) {
            String type = scanner.next();
            if (!scanner.hasNextInt()) {
                break;
            }
            int amount = scanner.nextInt();
            operations.add(new Operation(type, amount));
        }

        BankAccount account = accounts.get(0);
        for (Operation op : operations) {
            if (op.type.equalsIgnoreCase("deposit")) {
                account.deposit(op.amount);
            } else if (op.type.equalsIgnoreCase("withdraw")) {
                account.withdraw(op.amount);
            }
        }

        System.out.println(account.getBalance());

        scanner.close();
    }
}
