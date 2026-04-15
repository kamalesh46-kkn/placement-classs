import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeePayrollSystem {

    private static abstract class Employee {
        protected final int id;
        protected String name;
        protected double baseSalary;

        protected Employee(int id, String name, double baseSalary) {
            this.id = id;
            this.name = name;
            this.baseSalary = baseSalary;
        }

        protected abstract double allowance();

        protected double grossSalary() {
            return baseSalary + allowance();
        }

        protected double tax() {
            double gross = grossSalary();
            if (gross <= 300000) return gross * 0.05;
            if (gross <= 600000) return gross * 0.10;
            return gross * 0.20;
        }

        protected double netSalary() {
            return grossSalary() - tax();
        }

        protected void printSlip() {
            System.out.println("\n======== Salary Slip ========");
            System.out.println("Employee ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Type: " + this.getClass().getSimpleName());
            System.out.printf("Base salary: %.2f%n", baseSalary);
            System.out.printf("Allowance: %.2f%n", allowance());
            System.out.printf("Gross salary: %.2f%n", grossSalary());
            System.out.printf("Tax: %.2f%n", tax());
            System.out.printf("Net salary: %.2f%n", netSalary());
            System.out.println("=============================");
        }
    }

    private static class Manager extends Employee {
        private Manager(int id, String name, double baseSalary) {
            super(id, name, baseSalary);
        }

        @Override
        protected double allowance() {
            return baseSalary * 0.25;
        }
    }

    private static class Developer extends Employee {
        private Developer(int id, String name, double baseSalary) {
            super(id, name, baseSalary);
        }

        @Override
        protected double allowance() {
            return baseSalary * 0.15;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Employee Payroll System ===");
            System.out.println("1) Add employee");
            System.out.println("2) Generate salary slip");
            System.out.println("3) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                addEmployee(sc, employees);
            } else if (choice == 2) {
                generateSlip(sc, employees);
            } else if (choice == 3) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void addEmployee(Scanner sc, List<Employee> employees) {
        int id = readPositiveInt(sc, "Employee ID: ");
        if (findById(employees, id) != null) {
            System.out.println("This ID already exists.");
            return;
        }

        System.out.print("Name: ");
        String name = readNonEmptyLine(sc);

        System.out.println("Type: 1) Manager  2) Developer");
        int type = readRangeInt(sc, "Choose: ", 1, 2);

        double salary = readPositiveDouble(sc, "Base salary: ");

        if (type == 1) {
            employees.add(new Manager(id, name, salary));
        } else {
            employees.add(new Developer(id, name, salary));
        }

        System.out.println("Employee added.");
    }

    private static void generateSlip(Scanner sc, List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employees yet.");
            return;
        }

        int id = readPositiveInt(sc, "Employee ID: ");
        Employee e = findById(employees, id);
        if (e == null) {
            System.out.println("Employee not found.");
            return;
        }

        e.printSlip();
    }

    private static Employee findById(List<Employee> employees, int id) {
        for (Employee e : employees) {
            if (e.id == id) return e;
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

    private static double readPositiveDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            double v = readDouble(sc);
            if (v > 0) return v;
            System.out.println("Value must be positive.");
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
