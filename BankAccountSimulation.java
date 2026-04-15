import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankAccountSimulation {

    private static class Account {
        private final String accountNumber;
        private String holderName;
        private double balance;
        private final List<String> history;

        private Account(String accountNumber, String holderName, double balance) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = balance;
            this.history = new ArrayList<>();
            addHistory("Account created. Opening balance: " + balance);
        }

        private void addHistory(String line) {
            history.add(line);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Account> accounts = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Bank Account Simulation ===");
            System.out.println("1) Create account");
            System.out.println("2) Deposit");
            System.out.println("3) Withdraw");
            System.out.println("4) View account details");
            System.out.println("5) Transfer money");
            System.out.println("6) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                createAccount(sc, accounts);
            } else if (choice == 2) {
                deposit(sc, accounts);
            } else if (choice == 3) {
                withdraw(sc, accounts);
            } else if (choice == 4) {
                viewDetails(sc, accounts);
            } else if (choice == 5) {
                transfer(sc, accounts);
            } else if (choice == 6) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void createAccount(Scanner sc, List<Account> accounts) {
        System.out.print("Account number: ");
        String accNo = readNonEmptyLine(sc);
        if (findByNumber(accounts, accNo) != null) {
            System.out.println("This account number already exists.");
            return;
        }

        System.out.print("Account holder name: ");
        String name = readNonEmptyLine(sc);

        double balance = readNonNegativeDouble(sc, "Opening balance: ");
        accounts.add(new Account(accNo, name, balance));
        System.out.println("Account created.");
    }

    private static void deposit(Scanner sc, List<Account> accounts) {
        Account a = findAccountOrNull(sc, accounts);
        if (a == null) return;

        double amount = readPositiveDouble(sc, "Deposit amount: ");
        a.balance += amount;
        a.addHistory("Deposited " + amount + ". New balance: " + a.balance);
        System.out.println("Deposit successful. New balance: " + a.balance);
    }

    private static void withdraw(Scanner sc, List<Account> accounts) {
        Account a = findAccountOrNull(sc, accounts);
        if (a == null) return;

        double amount = readPositiveDouble(sc, "Withdraw amount: ");
        if (amount > a.balance) {
            System.out.println("Not enough balance. Cannot withdraw.");
            return;
        }

        a.balance -= amount;
        a.addHistory("Withdrew " + amount + ". New balance: " + a.balance);
        System.out.println("Withdraw successful. New balance: " + a.balance);
    }

    private static void viewDetails(Scanner sc, List<Account> accounts) {
        Account a = findAccountOrNull(sc, accounts);
        if (a == null) return;

        System.out.println("\nAccount number: " + a.accountNumber);
        System.out.println("Name: " + a.holderName);
        System.out.println("Balance: " + a.balance);
        System.out.println("\nTransaction history (latest last):");
        if (a.history.isEmpty()) {
            System.out.println("(empty)");
        } else {
            for (String line : a.history) {
                System.out.println("- " + line);
            }
        }
    }

    private static void transfer(Scanner sc, List<Account> accounts) {
        System.out.print("From account number: ");
        String fromNo = readNonEmptyLine(sc);
        Account from = findByNumber(accounts, fromNo);
        if (from == null) {
            System.out.println("Source account not found.");
            return;
        }

        System.out.print("To account number: ");
        String toNo = readNonEmptyLine(sc);
        Account to = findByNumber(accounts, toNo);
        if (to == null) {
            System.out.println("Destination account not found.");
            return;
        }

        if (from.accountNumber.equals(to.accountNumber)) {
            System.out.println("Cannot transfer to the same account.");
            return;
        }

        double amount = readPositiveDouble(sc, "Transfer amount: ");
        if (amount > from.balance) {
            System.out.println("Not enough balance in source account.");
            return;
        }

        from.balance -= amount;
        to.balance += amount;
        from.addHistory("Transferred " + amount + " to " + to.accountNumber + ". Balance: " + from.balance);
        to.addHistory("Received " + amount + " from " + from.accountNumber + ". Balance: " + to.balance);
        System.out.println("Transfer completed.");
    }

    private static Account findAccountOrNull(Scanner sc, List<Account> accounts) {
        System.out.print("Account number: ");
        String accNo = readNonEmptyLine(sc);
        Account a = findByNumber(accounts, accNo);
        if (a == null) {
            System.out.println("Account not found.");
        }
        return a;
    }

    private static Account findByNumber(List<Account> accounts, String number) {
        for (Account a : accounts) {
            if (a.accountNumber.equals(number)) return a;
        }
        return null;
    }

    private static int readInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }

    private static double readNonNegativeDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            double v = readDouble(sc);
            if (v >= 0) return v;
            System.out.println("Amount cannot be negative.");
        }
    }

    private static double readPositiveDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            double v = readDouble(sc);
            if (v > 0) return v;
            System.out.println("Amount must be greater than zero.");
        }
    }

    private static String readNonEmptyLine(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Please enter a value: ");
        }
    }
}
