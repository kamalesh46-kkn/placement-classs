import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryManagementSystem {

    private static class Book {
        private final String id;
        private final String title;
        private final String author;
        private boolean issued;
        private String issuedTo;

        private Book(String id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.issued = false;
            this.issuedTo = "";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1) Add book");
            System.out.println("2) Issue book");
            System.out.println("3) Return book");
            System.out.println("4) Display available books");
            System.out.println("5) Search by title or author");
            System.out.println("6) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                addBook(sc, books);
            } else if (choice == 2) {
                issueBook(sc, books);
            } else if (choice == 3) {
                returnBook(sc, books);
            } else if (choice == 4) {
                displayAvailable(books);
            } else if (choice == 5) {
                search(sc, books);
            } else if (choice == 6) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void addBook(Scanner sc, List<Book> books) {
        System.out.print("Book ID: ");
        String id = readNonEmptyLine(sc);
        if (findById(books, id) != null) {
            System.out.println("This book ID already exists.");
            return;
        }

        System.out.print("Title: ");
        String title = readNonEmptyLine(sc);

        System.out.print("Author: ");
        String author = readNonEmptyLine(sc);

        books.add(new Book(id, title, author));
        System.out.println("Book added.");
    }

    private static void issueBook(Scanner sc, List<Book> books) {
        System.out.print("Book ID to issue: ");
        String id = readNonEmptyLine(sc);
        Book b = findById(books, id);
        if (b == null) {
            System.out.println("Book not found.");
            return;
        }

        if (b.issued) {
            System.out.println("This book is already issued to: " + b.issuedTo);
            return;
        }

        System.out.print("Issue to (user name): ");
        String user = readNonEmptyLine(sc);
        b.issued = true;
        b.issuedTo = user;
        System.out.println("Book issued.");
    }

    private static void returnBook(Scanner sc, List<Book> books) {
        System.out.print("Book ID to return: ");
        String id = readNonEmptyLine(sc);
        Book b = findById(books, id);
        if (b == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!b.issued) {
            System.out.println("This book is not issued.");
            return;
        }

        b.issued = false;
        b.issuedTo = "";
        System.out.println("Book returned.");
    }

    private static void displayAvailable(List<Book> books) {
        boolean any = false;
        System.out.println("\nAvailable books:");
        for (Book b : books) {
            if (!b.issued) {
                any = true;
                System.out.println("- " + b.id + " | " + b.title + " | " + b.author);
            }
        }
        if (!any) {
            System.out.println("(none)");
        }
    }

    private static void search(Scanner sc, List<Book> books) {
        System.out.print("Search text (title or author): ");
        String q = readNonEmptyLine(sc).toLowerCase();

        boolean found = false;
        for (Book b : books) {
            if (b.title.toLowerCase().contains(q) || b.author.toLowerCase().contains(q)) {
                found = true;
                String status = b.issued ? ("issued to " + b.issuedTo) : "available";
                System.out.println("- " + b.id + " | " + b.title + " | " + b.author + " | " + status);
            }
        }

        if (!found) {
            System.out.println("No matches.");
        }
    }

    private static Book findById(List<Book> books, String id) {
        for (Book b : books) {
            if (b.id.equals(id)) return b;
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

    private static String readNonEmptyLine(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Please enter a value: ");
        }
    }
}
