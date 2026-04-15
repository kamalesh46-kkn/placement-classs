import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileBasedContactManagementSystem {

    private static class Contact {
        private final String name;
        private final String phone;

        private Contact(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }

        private String toLine() {
            return name + "|" + phone;
        }

        private static Contact fromLine(String line) {
            String[] p = line.split("\\|");
            if (p.length != 2) return null;
            String n = p[0].trim();
            String ph = p[1].trim();
            if (n.isEmpty() || ph.isEmpty()) return null;
            return new Contact(n, ph);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Path file = Path.of("contacts.txt");

        while (true) {
            System.out.println("\n=== Contact Management (File) ===");
            System.out.println("1) Add contact");
            System.out.println("2) Delete contact");
            System.out.println("3) Search contact");
            System.out.println("4) Show all contacts");
            System.out.println("5) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            try {
                if (choice == 1) {
                    addContact(sc, file);
                } else if (choice == 2) {
                    deleteContact(sc, file);
                } else if (choice == 3) {
                    searchContact(sc, file);
                } else if (choice == 4) {
                    showAll(file);
                } else if (choice == 5) {
                    System.out.println("Bye.");
                    break;
                } else {
                    System.out.println("Invalid choice.");
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }
    }

    private static void addContact(Scanner sc, Path file) throws IOException {
        System.out.print("Name: ");
        String name = readNonEmptyLine(sc);

        System.out.print("Phone: ");
        String phone = readNonEmptyLine(sc);

        Contact c = new Contact(name, phone);
        Files.writeString(file, c.toLine() + System.lineSeparator(), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);

        System.out.println("Saved to contacts.txt");
    }

    private static void deleteContact(Scanner sc, Path file) throws IOException {
        if (!Files.exists(file)) {
            System.out.println("No contacts file yet.");
            return;
        }

        System.out.print("Phone to delete: ");
        String phone = readNonEmptyLine(sc);

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        List<String> kept = new ArrayList<>();
        boolean removed = false;

        for (String line : lines) {
            Contact c = Contact.fromLine(line);
            if (c == null) {
                kept.add(line);
                continue;
            }
            if (c.phone.equals(phone) && !removed) {
                removed = true;
                continue;
            }
            kept.add(line);
        }

        if (!removed) {
            System.out.println("Contact not found.");
            return;
        }

        Files.write(file, kept, StandardCharsets.UTF_8);
        System.out.println("Deleted.");
    }

    private static void searchContact(Scanner sc, Path file) throws IOException {
        if (!Files.exists(file)) {
            System.out.println("No contacts file yet.");
            return;
        }

        System.out.print("Search by name or phone (partial match): ");
        String q = readNonEmptyLine(sc).toLowerCase();

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        boolean found = false;
        for (String line : lines) {
            Contact c = Contact.fromLine(line);
            if (c == null) continue;
            if (c.name.toLowerCase().contains(q) || c.phone.toLowerCase().contains(q)) {
                found = true;
                System.out.println("- " + c.name + " | " + c.phone);
            }
        }

        if (!found) {
            System.out.println("No matches.");
        }
    }

    private static void showAll(Path file) throws IOException {
        if (!Files.exists(file)) {
            System.out.println("No contacts file yet.");
            return;
        }

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        if (lines.isEmpty()) {
            System.out.println("(empty)");
            return;
        }

        System.out.println("\nAll contacts:");
        for (String line : lines) {
            Contact c = Contact.fromLine(line);
            if (c == null) {
                System.out.println("(bad line) " + line);
            } else {
                System.out.println("- " + c.name + " | " + c.phone);
            }
        }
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

    private static String readNonEmptyLine(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Please enter a value: ");
        }
    }
}
