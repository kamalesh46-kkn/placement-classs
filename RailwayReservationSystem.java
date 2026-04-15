import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RailwayReservationSystem {

    private static class Train {
        private final String code;
        private final int totalSeats;
        private int bookedSeats;

        private Train(String code, int totalSeats) {
            this.code = code;
            this.totalSeats = totalSeats;
            this.bookedSeats = 0;
        }

        private int availableSeats() {
            return totalSeats - bookedSeats;
        }
    }

    private static class Ticket {
        private final String ticketId;
        private final String trainCode;
        private final String passengerName;
        private final int seats;

        private Ticket(String ticketId, String trainCode, String passengerName, int seats) {
            this.ticketId = ticketId;
            this.trainCode = trainCode;
            this.passengerName = passengerName;
            this.seats = seats;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Train> trains = new ArrayList<>();
        trains.add(new Train("T101", 20));
        trains.add(new Train("T202", 10));

        List<Ticket> tickets = new ArrayList<>();
        int nextTicketNumber = 1001;

        while (true) {
            System.out.println("\n=== Railway Reservation System ===");
            System.out.println("1) View seat availability");
            System.out.println("2) Book ticket");
            System.out.println("3) Cancel ticket");
            System.out.println("4) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                showAvailability(trains);
            } else if (choice == 2) {
                nextTicketNumber = bookTicket(sc, trains, tickets, nextTicketNumber);
            } else if (choice == 3) {
                cancelTicket(sc, trains, tickets);
            } else if (choice == 4) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void showAvailability(List<Train> trains) {
        System.out.println("\nTrains:");
        for (Train t : trains) {
            System.out.println("- " + t.code + " | Available seats: " + t.availableSeats() + " / " + t.totalSeats);
        }
    }

    private static int bookTicket(Scanner sc, List<Train> trains, List<Ticket> tickets, int nextTicketNumber) {
        System.out.print("Train code: ");
        String code = readNonEmptyLine(sc);
        Train t = findTrain(trains, code);
        if (t == null) {
            System.out.println("Train not found.");
            return nextTicketNumber;
        }

        int seats = readPositiveInt(sc, "Enter number of seats: ");
        if (seats > t.availableSeats()) {
            System.out.println("Not enough seats.");
            return nextTicketNumber;
        }

        System.out.print("Passenger name: ");
        String name = readNonEmptyLine(sc);

        t.bookedSeats += seats;

        String ticketId = "TKT" + nextTicketNumber;
        nextTicketNumber++;

        tickets.add(new Ticket(ticketId, t.code, name, seats));
        System.out.println("Booking successful.");
        System.out.println("Ticket ID: " + ticketId);
        return nextTicketNumber;
    }

    private static void cancelTicket(Scanner sc, List<Train> trains, List<Ticket> tickets) {
        System.out.print("Ticket ID: ");
        String id = readNonEmptyLine(sc);

        Ticket found = null;
        for (Ticket tk : tickets) {
            if (tk.ticketId.equals(id)) {
                found = tk;
                break;
            }
        }

        if (found == null) {
            System.out.println("Ticket not found.");
            return;
        }

        Train t = findTrain(trains, found.trainCode);
        if (t == null) {
            System.out.println("Train not found for this ticket.");
            return;
        }

        t.bookedSeats -= found.seats;
        if (t.bookedSeats < 0) t.bookedSeats = 0;

        tickets.remove(found);
        System.out.println("Ticket cancelled.");
    }

    private static Train findTrain(List<Train> trains, String code) {
        for (Train t : trains) {
            if (t.code.equalsIgnoreCase(code)) return t;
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

    private static String readNonEmptyLine(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Please enter a value: ");
        }
    }
}
