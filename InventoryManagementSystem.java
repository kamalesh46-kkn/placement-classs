import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InventoryManagementSystem {

    private static class Product {
        private final String id;
        private String name;
        private int quantity;
        private double price;

        private Product(String id, String name, int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        private double lineValue() {
            return quantity * price;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Product> products = new ArrayList<>();
        final int lowStockLimit = 5;

        while (true) {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1) Add product");
            System.out.println("2) Update stock");
            System.out.println("3) Remove product");
            System.out.println("4) Display inventory");
            System.out.println("5) Total inventory value");
            System.out.println("6) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                addProduct(sc, products);
            } else if (choice == 2) {
                updateStock(sc, products);
            } else if (choice == 3) {
                removeProduct(sc, products);
            } else if (choice == 4) {
                displayInventory(products, lowStockLimit);
            } else if (choice == 5) {
                totalValue(products);
            } else if (choice == 6) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void addProduct(Scanner sc, List<Product> products) {
        System.out.print("Product ID: ");
        String id = readNonEmptyLine(sc);
        if (findById(products, id) != null) {
            System.out.println("This product ID already exists.");
            return;
        }

        System.out.print("Name: ");
        String name = readNonEmptyLine(sc);

        int qty = readNonNegativeInt(sc, "Quantity: ");
        double price = readNonNegativeDouble(sc, "Price per unit: ");

        products.add(new Product(id, name, qty, price));
        System.out.println("Product added.");
    }

    private static void updateStock(Scanner sc, List<Product> products) {
        System.out.print("Product ID: ");
        String id = readNonEmptyLine(sc);
        Product p = findById(products, id);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println("1) Set quantity  2) Add stock  3) Reduce stock");
        int op = readRangeInt(sc, "Choose: ", 1, 3);

        if (op == 1) {
            int qty = readNonNegativeInt(sc, "New quantity: ");
            p.quantity = qty;
        } else if (op == 2) {
            int add = readPositiveInt(sc, "Add quantity: ");
            p.quantity += add;
        } else {
            int rem = readPositiveInt(sc, "Reduce quantity: ");
            if (rem > p.quantity) {
                System.out.println("Cannot reduce more than available stock.");
                return;
            }
            p.quantity -= rem;
        }

        System.out.println("Stock updated. Current quantity: " + p.quantity);
    }

    private static void removeProduct(Scanner sc, List<Product> products) {
        System.out.print("Product ID to remove: ");
        String id = readNonEmptyLine(sc);
        Product p = findById(products, id);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }
        products.remove(p);
        System.out.println("Removed.");
    }

    private static void displayInventory(List<Product> products, int lowStockLimit) {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\nID\tName\t\tQty\tPrice\tLine value\tAlert");
        System.out.println("----------------------------------------------------------------");
        for (Product p : products) {
            String alert = p.quantity <= lowStockLimit ? "LOW STOCK" : "";
            System.out.printf(
                    "%s\t%s\t\t%d\t%.2f\t%.2f\t\t%s%n",
                    p.id, p.name, p.quantity, p.price, p.lineValue(), alert
            );
        }
    }

    private static void totalValue(List<Product> products) {
        double total = 0;
        for (Product p : products) {
            total += p.lineValue();
        }
        System.out.printf("Total inventory value: %.2f%n", total);
    }

    private static Product findById(List<Product> products, String id) {
        for (Product p : products) {
            if (p.id.equals(id)) return p;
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

    private static int readPositiveInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            int v = readInt(sc);
            if (v > 0) return v;
            System.out.println("Value must be positive.");
        }
    }

    private static int readNonNegativeInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            int v = readInt(sc);
            if (v >= 0) return v;
            System.out.println("Value cannot be negative.");
        }
    }

    private static int readRangeInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            int v = readInt(sc);
            if (v >= min && v <= max) return v;
            System.out.println("Enter a value between " + min + " and " + max + ".");
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static double readNonNegativeDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            double v = readDouble(sc);
            if (v >= 0) return v;
            System.out.println("Value cannot be negative.");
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
