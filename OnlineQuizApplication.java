import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OnlineQuizApplication {

    private static class Question {
        private final String text;
        private final String[] options;
        private final int correctIndex;

        private Question(String text, String[] options, int correctIndex) {
            this.text = text;
            this.options = options;
            this.correctIndex = correctIndex;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Question> quiz = new ArrayList<>();
        quiz.add(new Question(
                "What is 7 + 5?",
                new String[]{"10", "12", "13", "15"},
                1
        ));
        quiz.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"extends", "implements", "super", "this"},
                0
        ));
        quiz.add(new Question(
                "Which collection stores key-value pairs?",
                new String[]{"List", "Set", "Map", "Queue"},
                2
        ));

        System.out.println("=== Online Quiz ===");
        System.out.println("Answer with option number (1-4).");

        int score = 0;
        List<Integer> userAnswers = new ArrayList<>();

        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);
            System.out.println("\nQ" + (i + 1) + ". " + q.text);
            for (int o = 0; o < q.options.length; o++) {
                System.out.println((o + 1) + ") " + q.options[o]);
            }

            int ans = readRangeInt(sc, "Your answer: ", 1, 4);
            int idx = ans - 1;
            userAnswers.add(idx);
            if (idx == q.correctIndex) {
                score++;
            }
        }

        System.out.println("\n=== Result ===");
        System.out.println("Score: " + score + " / " + quiz.size());

        System.out.println("\nCorrect answers:");
        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);
            int correct = q.correctIndex + 1;
            int yours = userAnswers.get(i) + 1;
            System.out.println("Q" + (i + 1) + ": correct option = " + correct + " | your answer = " + yours);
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

    private static int readRangeInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            int v = readInt(sc);
            if (v >= min && v <= max) return v;
            System.out.println("Enter a value between " + min + " and " + max + ".");
        }
    }
}
