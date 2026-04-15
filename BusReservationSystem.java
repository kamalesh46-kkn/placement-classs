import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BusReservationSystem {

    private static class Bus {
        private final String busId;
        private final int seats;
        private final String[] seatStatus;

        private Bus(String busId, int seats) {
            this.busId = busId;
            this.seats = seats;
            this.seatStatus = new String[seats];
            for (int i = 0; i < seats; i++) {
                seatStatus[i] = "FREE";
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Bus> buses = new ArrayList<>();
        buses.add(new Bus("B1", 10));
        buses.add(new Bus("B2", 8));

        while (true) {
            System.out.println("\n=== Bus Reservation System ===");
            System.out.println("1) Show buses");
            System.out.println("2) Show seat status");
            System.out.println("3) Book seat");
            System.out.println("4) Cancel booking");
            System.out.println("5) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                showBuses(buses);
            } else if (choice == 2) {
                showSeats(sc, buses);
            } else if (choice == 3) {
                bookSeat(sc, buses);
            } else if (choice == 4) {
                cancelSeat(sc, buses);
            } else if (choice == 5) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void showBuses(List<Bus> buses) {
        System.out.println("\nBuses:");
        for (Bus b : buses) {
            System.out.println("- " + b.busId + " | Seats: " + b.seats);
        }
    }

    private static Bus findBus(List<Bus> buses, String id) {
        for (Bus b : buses) {
            if (b.busId.equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    private static void showSeats(Scanner sc, List<Bus> buses) {
        System.out.print("Bus ID: ");
        String id = readNonEmptyLine(sc);
        Bus b = findBus(buses, id);
        if (b == null) {
            System.out.println("Bus not found.");
            return;
        }

        System.out.println("\nSeat status for bus " + b.busId + ":");
        for (int i = 0; i < b.seats; i++) {
            int seatNo = i + 1;
            System.out.println("- Seat " + seatNo + ": " + b.seatStatus[i]);
        }
    }

    private static void bookSeat(Scanner sc, List<Bus> buses) {
        System.out.print("Bus ID: ");
        String id = readNonEmptyLine(sc);
        Bus b = findBus(buses, id);
        if (b == null) {
            System.out.println("Bus not found.");
            return;
        }

        int seatNo = readRangeInt(sc, "Seat number (1-" + b.seats + "): ", 1, b.seats);
        int idx = seatNo - 1;

        if (!b.seatStatus[idx].equals("FREE")) {
            System.out.println("Seat already booked by: " + b.seatStatus[idx]);
            return;
        }

        System.out.print("Passenger name: ");
        String name = readNonEmptyLine(sc);

        b.seatStatus[idx] = name;
        System.out.println("Booked seat " + seatNo + " for " + name + ".");
    }

    private static void cancelSeat(Scanner sc, List<Bus> buses) {
        System.out.print("Bus ID: ");
        String id = readNonEmptyLine(sc);
        Bus b = findBus(buses, id);
        if (b == null) {
            System.out.println("Bus not found.");
            return;
        }

        int seatNo = readRangeInt(sc, "Seat number (1-" + b.seats + "): ", 1, b.seats);
        int idx = seatNo - 1;

        if (b.seatStatus[idx].equals("FREE")) {
            System.out.println("This seat is not booked.");
            return;
        }

        b.seatStatus[idx] = "FREE";
        System.out.println("Cancelled booking for seat " + seatNo + ".");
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
