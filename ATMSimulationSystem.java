import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ATMSimulationSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final String correctPin = "1234";
        final int maxAttempts = 3;
        final double dailyWithdrawLimit = 20000;

        double balance = 10000;
        List<String> miniStatement = new ArrayList<>();

        int attempts = 0;
        while (attempts < maxAttempts) {
            System.out.print("Enter PIN: ");
            String pin = sc.nextLine().trim();

            if (!pin.equals(correctPin)) {
                attempts++;
                System.out.println("Wrong PIN. Attempts left: " + (maxAttempts - attempts));
                continue;
            }

            double withdrawnToday = 0;

            while (true) {
                System.out.println("\n=== ATM ===");
                System.out.println("1) Balance");
                System.out.println("2) Deposit");
                System.out.println("3) Withdraw");
                System.out.println("4) Mini statement");
                System.out.println("5) Logout");
                System.out.print("Choose: ");

                int choice = readInt(sc);
                if (choice == 1) {
                    System.out.println("Balance: " + balance);
                } else if (choice == 2) {
                    double amt = readPositiveDouble(sc, "Deposit amount: ");
                    balance += amt;
                    String line = "Deposited " + amt + ". Balance: " + balance;
                    miniStatement.add(line);
                    System.out.println(line);
                } else if (choice == 3) {
                    double amt = readPositiveDouble(sc, "Withdraw amount: ");
                    if (amt > balance) {
                        System.out.println("Not enough balance.");
                        continue;
                    }
                    if (withdrawnToday + amt > dailyWithdrawLimit) {
                        System.out.println("Daily withdrawal limit exceeded.");
                        System.out.println("Limit per day: " + dailyWithdrawLimit);
                        System.out.println("Already withdrawn today: " + withdrawnToday);
                        continue;
                    }

                    balance -= amt;
                    withdrawnToday += amt;
                    String line = "Withdrew " + amt + ". Balance: " + balance;
                    miniStatement.add(line);
                    System.out.println(line);
                } else if (choice == 4) {
                    System.out.println("\nMini statement (oldest first):");
                    if (miniStatement.isEmpty()) {
                        System.out.println("(no transactions yet)");
                    } else {
                        for (String line : miniStatement) {
                            System.out.println("- " + line);
                        }
                    }
                } else if (choice == 5) {
                    System.out.println("Logged out.");
                    return;
                } else {
                    System.out.println("Invalid choice.");
                }
            }
        }

        System.out.println("Too many wrong PIN attempts. Card blocked.");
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

    private static double readPositiveDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            double v = readDouble(sc);
            if (v > 0) return v;
            System.out.println("Amount must be greater than zero.");
        }
    }
}
