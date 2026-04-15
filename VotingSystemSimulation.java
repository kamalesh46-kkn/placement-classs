import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class VotingSystemSimulation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> registeredVoters = new ArrayList<>();
        List<String> votedVoters = new ArrayList<>();

        Map<String, Integer> votes = new LinkedHashMap<>();
        votes.put("Alice", 0);
        votes.put("Bob", 0);
        votes.put("Charlie", 0);

        while (true) {
            System.out.println("\n=== Voting System ===");
            System.out.println("1) Register voter");
            System.out.println("2) Cast vote");
            System.out.println("3) Show results");
            System.out.println("4) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                registerVoter(sc, registeredVoters);
            } else if (choice == 2) {
                castVote(sc, registeredVoters, votedVoters, votes);
            } else if (choice == 3) {
                showResults(votes);
            } else if (choice == 4) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void registerVoter(Scanner sc, List<String> registeredVoters) {
        System.out.print("Voter ID (unique): ");
        String id = readNonEmptyLine(sc);

        if (registeredVoters.contains(id)) {
            System.out.println("This voter is already registered.");
            return;
        }

        registeredVoters.add(id);
        System.out.println("Registered.");
    }

    private static void castVote(
            Scanner sc,
            List<String> registeredVoters,
            List<String> votedVoters,
            Map<String, Integer> votes
    ) {
        System.out.print("Voter ID: ");
        String id = readNonEmptyLine(sc);

        if (!registeredVoters.contains(id)) {
            System.out.println("Voter not registered.");
            return;
        }

        if (votedVoters.contains(id)) {
            System.out.println("You have already voted.");
            return;
        }

        System.out.println("Candidates:");
        List<String> names = new ArrayList<>(votes.keySet());
        for (int i = 0; i < names.size(); i++) {
            System.out.println((i + 1) + ") " + names.get(i));
        }

        int pick = readRangeInt(sc, "Choose candidate number: ", 1, names.size());
        String candidate = names.get(pick - 1);

        votes.put(candidate, votes.get(candidate) + 1);
        votedVoters.add(id);

        System.out.println("Vote recorded for " + candidate + ".");
    }

    private static void showResults(Map<String, Integer> votes) {
        System.out.println("\nResults:");
        int total = 0;
        for (int v : votes.values()) total += v;

        for (Map.Entry<String, Integer> e : votes.entrySet()) {
            System.out.println("- " + e.getKey() + ": " + e.getValue());
        }
        System.out.println("Total votes: " + total);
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

    private static String readNonEmptyLine(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Please enter a value: ");
        }
    }
}
