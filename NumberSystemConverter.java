import java.util.Scanner;

public class NumberSystemConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Number System Converter ===");
            System.out.println("1) Binary -> Decimal");
            System.out.println("2) Decimal -> Binary");
            System.out.println("3) Octal -> Decimal");
            System.out.println("4) Decimal -> Octal");
            System.out.println("5) Hex -> Decimal");
            System.out.println("6) Decimal -> Hex");
            System.out.println("7) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                String bin = readBinaryString(sc);
                int dec = Integer.parseInt(bin, 2);
                System.out.println("Decimal: " + dec);
            } else if (choice == 2) {
                int dec = readNonNegativeInt(sc, "Enter decimal: ");
                System.out.println("Binary: " + Integer.toBinaryString(dec));
            } else if (choice == 3) {
                String oct = readOctalString(sc);
                int dec = Integer.parseInt(oct, 8);
                System.out.println("Decimal: " + dec);
            } else if (choice == 4) {
                int dec = readNonNegativeInt(sc, "Enter decimal: ");
                System.out.println("Octal: " + Integer.toOctalString(dec));
            } else if (choice == 5) {
                String hex = readHexString(sc);
                int dec = Integer.parseInt(hex, 16);
                System.out.println("Decimal: " + dec);
            } else if (choice == 6) {
                int dec = readNonNegativeInt(sc, "Enter decimal: ");
                System.out.println("Hex: " + Integer.toHexString(dec).toUpperCase());
            } else if (choice == 7) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static String readBinaryString(Scanner sc) {
        while (true) {
            System.out.print("Enter binary (only 0/1): ");
            String s = sc.nextLine().trim();
            if (s.matches("[01]+")) return s;
            System.out.println("Invalid binary string.");
        }
    }

    private static String readOctalString(Scanner sc) {
        while (true) {
            System.out.print("Enter octal (digits 0-7): ");
            String s = sc.nextLine().trim();
            if (s.matches("[0-7]+")) return s;
            System.out.println("Invalid octal string.");
        }
    }

    private static String readHexString(Scanner sc) {
        while (true) {
            System.out.print("Enter hexadecimal: ");
            String s = sc.nextLine().trim();
            if (s.matches("[0-9A-Fa-f]+")) return s;
            System.out.println("Invalid hexadecimal string.");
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

    private static int readNonNegativeInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            int v = readInt(sc);
            if (v >= 0) return v;
            System.out.println("Value cannot be negative.");
        }
    }
}
