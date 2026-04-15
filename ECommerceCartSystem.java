import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ECommerceCartSystem {

    private static class Product {
        private final String id;
        private final String name;
        private final double price;

        private Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }
    }

    private static class CartItem {
        private final Product product;
        private int qty;

        private CartItem(Product product, int qty) {
            this.product = product;
            this.qty = qty;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Product> catalog = new ArrayList<>();
        catalog.add(new Product("P1", "Notebook", 40));
        catalog.add(new Product("P2", "Pen", 10));
        catalog.add(new Product("P3", "Water Bottle", 250));

        List<CartItem> cart = new ArrayList<>();

        while (true) {
            System.out.println("\n=== E-Commerce Cart ===");
            System.out.println("1) Show catalog");
            System.out.println("2) Add to cart");
            System.out.println("3) Remove from cart");
            System.out.println("4) View cart");
            System.out.println("5) Checkout (apply discount)");
            System.out.println("6) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                showCatalog(catalog);
            } else if (choice == 2) {
                addToCart(sc, catalog, cart);
            } else if (choice == 3) {
                removeFromCart(sc, cart);
            } else if (choice == 4) {
                viewCart(cart);
            } else if (choice == 5) {
                checkout(sc, cart);
            } else if (choice == 6) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void showCatalog(List<Product> catalog) {
        System.out.println("\nCatalog:");
        for (Product p : catalog) {
            System.out.println("- " + p.id + " | " + p.name + " | Rs " + p.price);
        }
    }

    private static void addToCart(Scanner sc, List<Product> catalog, List<CartItem> cart) {
        System.out.print("Product ID: ");
        String id = readNonEmptyLine(sc);
        Product p = findProduct(catalog, id);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        int qty = readPositiveInt(sc, "Quantity: ");
        CartItem existing = findCartItem(cart, id);
        if (existing == null) {
            cart.add(new CartItem(p, qty));
        } else {
            existing.qty += qty;
        }

        System.out.println("Added to cart.");
    }

    private static void removeFromCart(Scanner sc, List<CartItem> cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.print("Product ID to remove: ");
        String id = readNonEmptyLine(sc);
        CartItem item = findCartItem(cart, id);
        if (item == null) {
            System.out.println("Item not in cart.");
            return;
        }

        cart.remove(item);
        System.out.println("Removed.");
    }

    private static void viewCart(List<CartItem> cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\nID\tName\t\tQty\tLine total");
        double total = 0;
        for (CartItem c : cart) {
            double line = c.product.price * c.qty;
            total += line;
            System.out.printf(
                    "%s\t%s\t\t%d\t%.2f%n",
                    c.product.id, c.product.name, c.qty, line
            );
        }
        System.out.printf("Total (before discount): %.2f%n", total);
    }

    private static void checkout(Scanner sc, List<CartItem> cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        double total = 0;
        for (CartItem c : cart) {
            total += c.product.price * c.qty;
        }

        System.out.println("Simple discount rule:");
        System.out.println("- If total >= 500: 10% off");
        System.out.println("- Else if total >= 200: 5% off");

        double discount = 0;
        if (total >= 500) {
            discount = total * 0.10;
        } else if (total >= 200) {
            discount = total * 0.05;
        }

        double payable = total - discount;

        System.out.printf("Total: %.2f%n", total);
        System.out.printf("Discount: %.2f%n", discount);
        System.out.printf("Payable: %.2f%n", payable);

        System.out.print("Confirm payment? (y/n): ");
        String yn = sc.nextLine().trim().toLowerCase();
        if (yn.equals("y") || yn.equals("yes")) {
            cart.clear();
            System.out.println("Payment successful. Cart cleared.");
        } else {
            System.out.println("Checkout cancelled.");
        }
    }

    private static Product findProduct(List<Product> catalog, String id) {
        for (Product p : catalog) {
            if (p.id.equals(id)) return p;
        }
        return null;
    }

    private static CartItem findCartItem(List<CartItem> cart, String productId) {
        for (CartItem c : cart) {
            if (c.product.id.equals(productId)) return c;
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
            System.out.println("Quantity must be positive.");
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
