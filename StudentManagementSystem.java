import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class StudentManagementSystem {

    private static class Student {
        private final int id;
        private String name;
        private final List<Integer> marks;

        private Student(int id, String name, List<Integer> marks) {
            this.id = id;
            this.name = name;
            this.marks = new ArrayList<>(marks);
        }

        private double average() {
            if (marks.isEmpty()) return 0.0;
            int sum = 0;
            for (int m : marks) sum += m;
            return sum / (double) marks.size();
        }

        private String grade() {
            double avg = average();
            if (avg >= 90) return "A";
            if (avg >= 75) return "B";
            if (avg >= 60) return "C";
            return "F";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1) Add student");
            System.out.println("2) Display all");
            System.out.println("3) Search by ID");
            System.out.println("4) Update");
            System.out.println("5) Delete");
            System.out.println("6) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                addStudent(sc, students);
            } else if (choice == 2) {
                displayAll(students);
            } else if (choice == 3) {
                searchById(sc, students);
            } else if (choice == 4) {
                updateStudent(sc, students);
            } else if (choice == 5) {
                deleteStudent(sc, students);
            } else if (choice == 6) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void addStudent(Scanner sc, List<Student> students) {
        int id = readPositiveInt(sc, "Enter ID: ");
        if (findById(students, id) != null) {
            System.out.println("This ID already exists.");
            return;
        }

        System.out.print("Enter name: ");
        String name = readNonEmptyLine(sc);

        int subjectCount = readPositiveInt(sc, "How many subjects? ");
        List<Integer> marks = new ArrayList<>();
        for (int i = 1; i <= subjectCount; i++) {
            int m = readRangeInt(sc, "Marks for subject " + i + " (0-100): ", 0, 100);
            marks.add(m);
        }

        students.add(new Student(id, name, marks));
        System.out.println("Student added.");
    }

    private static void displayAll(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\nID\tName\t\tAvg\tGrade\tMarks");
        System.out.println("------------------------------------------------------------");
        for (Student s : students) {
            String marksStr = s.marks.stream().map(String::valueOf).collect(Collectors.joining(", "));
            System.out.printf("%d\t%s\t\t%.2f\t%s\t%s%n", s.id, s.name, s.average(), s.grade(), marksStr);
        }
    }

    private static void searchById(Scanner sc, List<Student> students) {
        int id = readPositiveInt(sc, "Enter ID to search: ");
        Student s = findById(students, id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Found:");
        System.out.println("ID: " + s.id);
        System.out.println("Name: " + s.name);
        System.out.printf("Average: %.2f%n", s.average());
        System.out.println("Grade: " + s.grade());
        System.out.println("Marks: " + s.marks);
    }

    private static void updateStudent(Scanner sc, List<Student> students) {
        int id = readPositiveInt(sc, "Enter ID to update: ");
        Student s = findById(students, id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("New name (leave blank to keep '" + s.name + "'): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) s.name = name;

        System.out.print("Update marks? (y/n): ");
        String yn = sc.nextLine().trim().toLowerCase();
        if (yn.equals("y") || yn.equals("yes")) {
            s.marks.clear();
            int subjectCount = readPositiveInt(sc, "How many subjects? ");
            for (int i = 1; i <= subjectCount; i++) {
                int m = readRangeInt(sc, "Marks for subject " + i + " (0-100): ", 0, 100);
                s.marks.add(m);
            }
        }

        System.out.println("Updated.");
    }

    private static void deleteStudent(Scanner sc, List<Student> students) {
        int id = readPositiveInt(sc, "Enter ID to delete: ");
        Student s = findById(students, id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        students.remove(s);
        System.out.println("Deleted.");
    }

    private static Student findById(List<Student> students, int id) {
        for (Student s : students) {
            if (s.id == id) return s;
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

    private static String readNonEmptyLine(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Please enter a non-empty value: ");
        }
    }
}
