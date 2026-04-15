import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Password Strength Checker ===");
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isLowerCase(ch)) hasLower = true;
            else if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else if (isSpecial(ch)) hasSpecial = true;
        }

        int score = 0;
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        if (hasLower) score++;
        if (hasUpper) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        String strength;
        if (score <= 2) strength = "Weak";
        else if (score <= 4) strength = "Medium";
        else strength = "Strong";

        System.out.println("\nStrength: " + strength);
        System.out.println("Length: " + password.length());
        System.out.println("Lowercase: " + (hasLower ? "yes" : "no"));
        System.out.println("Uppercase: " + (hasUpper ? "yes" : "no"));
        System.out.println("Digits: " + (hasDigit ? "yes" : "no"));
        System.out.println("Special characters: " + (hasSpecial ? "yes" : "no"));

        List<String> tips = new ArrayList<>();
        if (password.length() < 8) tips.add("Use at least 8 characters.");
        if (!hasLower) tips.add("Add lowercase letters.");
        if (!hasUpper) tips.add("Add uppercase letters.");
        if (!hasDigit) tips.add("Add digits.");
        if (!hasSpecial) tips.add("Add special characters like ! @ # $ % etc.");

        if (!tips.isEmpty()) {
            System.out.println("\nSuggestions:");
            for (String t : tips) {
                System.out.println("- " + t);
            }
        }
    }

    private static boolean isSpecial(char ch) {
        String special = "!@#$%^&*()_+-=[]{}|;:'\",.<>?/`~\\";
        return special.indexOf(ch) >= 0;
    }
}
