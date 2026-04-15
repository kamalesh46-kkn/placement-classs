import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HotelRoomBookingSystem {

    private static class Room {
        private final int number;
        private final String category;
        private boolean booked;
        private String customerName;
        private String customerPhone;

        private Room(int number, String category) {
            this.number = number;
            this.category = category;
            this.booked = false;
            this.customerName = "";
            this.customerPhone = "";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room(101, "AC"));
        rooms.add(new Room(102, "AC"));
        rooms.add(new Room(201, "Non-AC"));
        rooms.add(new Room(202, "Non-AC"));

        while (true) {
            System.out.println("\n=== Hotel Room Booking System ===");
            System.out.println("1) Show available rooms");
            System.out.println("2) Book a room");
            System.out.println("3) Cancel booking");
            System.out.println("4) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);
            if (choice == 1) {
                showAvailable(rooms);
            } else if (choice == 2) {
                bookRoom(sc, rooms);
            } else if (choice == 3) {
                cancelBooking(sc, rooms);
            } else if (choice == 4) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void showAvailable(List<Room> rooms) {
        System.out.println("\nAvailable rooms:");
        boolean any = false;
        for (Room r : rooms) {
            if (!r.booked) {
                any = true;
                System.out.println("- Room " + r.number + " (" + r.category + ")");
            }
        }
        if (!any) {
            System.out.println("(none)");
        }
    }

    private static void bookRoom(Scanner sc, List<Room> rooms) {
        System.out.println("Category: 1) AC  2) Non-AC");
        int cat = readRangeInt(sc, "Choose: ", 1, 2);
        String wanted = (cat == 1) ? "AC" : "Non-AC";

        Room picked = null;
        for (Room r : rooms) {
            if (!r.booked && r.category.equals(wanted)) {
                picked = r;
                break;
            }
        }

        if (picked == null) {
            System.out.println("No free rooms in this category.");
            return;
        }

        System.out.print("Customer name: ");
        String name = readNonEmptyLine(sc);

        System.out.print("Phone: ");
        String phone = readNonEmptyLine(sc);

        picked.booked = true;
        picked.customerName = name;
        picked.customerPhone = phone;

        System.out.println("Booked room " + picked.number + " (" + picked.category + ") for " + name + ".");
    }

    private static void cancelBooking(Scanner sc, List<Room> rooms) {
        int roomNo = readPositiveInt(sc, "Room number to cancel: ");
        Room r = findByNumber(rooms, roomNo);
        if (r == null) {
            System.out.println("Room number not found.");
            return;
        }

        if (!r.booked) {
            System.out.println("This room is not booked.");
            return;
        }

        r.booked = false;
        r.customerName = "";
        r.customerPhone = "";
        System.out.println("Booking cancelled for room " + roomNo + ".");
    }

    private static Room findByNumber(List<Room> rooms, int number) {
        for (Room r : rooms) {
            if (r.number == number) return r;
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
            System.out.print("Please enter a value: ");
        }
    }
}
