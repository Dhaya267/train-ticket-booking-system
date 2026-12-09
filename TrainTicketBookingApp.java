package com.codtech.train;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TrainTicketBookingApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Train> trains = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();
    private static int nextPnr = 100001;

    public static void main(String[] args) {
        addSampleTrains();
        System.out.println("======================================");
        System.out.println("       TRAIN TICKET BOOKING SYSTEM");
        System.out.println("======================================");

        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> displayTrains();
                case 2 -> searchTrains();
                case 3 -> bookTicket();
                case 4 -> checkPnrStatus();
                case 5 -> cancelTicket();
                case 6 -> System.out.println("Thank you for using the system!");
                default -> System.out.println("Invalid choice. Please select 1 to 6.");
            }
        } while (choice != 6);

        scanner.close();
    }

    private static void addSampleTrains() {
        trains.add(new Train(12601, "Chennai Express", "Chennai", "Mumbai", 5, 850.00));
        trains.add(new Train(12602, "Kaveri Express", "Chennai", "Bengaluru", 4, 450.00));
        trains.add(new Train(12603, "Pandian Express", "Chennai", "Madurai", 6, 520.00));
        trains.add(new Train(12604, "Coimbatore Express", "Chennai", "Coimbatore", 3, 600.00));
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. View all trains");
        System.out.println("2. Search trains");
        System.out.println("3. Book ticket");
        System.out.println("4. Check PNR status");
        System.out.println("5. Cancel ticket");
        System.out.println("6. Exit");
    }

    private static void displayTrains() {
        System.out.println("\nAvailable trains:");
        printTrainHeader();
        for (Train train : trains) {
            printTrain(train);
        }
    }

    private static void searchTrains() {
        System.out.print("Enter source station: ");
        String source = scanner.nextLine().trim();
        System.out.print("Enter destination station: ");
        String destination = scanner.nextLine().trim();

        boolean found = false;
        for (Train train : trains) {
            if (train.source.equalsIgnoreCase(source)
                    && train.destination.equalsIgnoreCase(destination)) {
                if (!found) {
                    printTrainHeader();
                }
                printTrain(train);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No sample train found for this route.");
        }
    }

    private static void bookTicket() {
        displayTrains();
        int trainNumber = readInt("\nEnter train number: ");
        Train selectedTrain = findTrain(trainNumber);

        if (selectedTrain == null) {
            System.out.println("Invalid train number.");
            return;
        }

        if (selectedTrain.availableSeats <= 0) {
            System.out.println("Sorry, no seats are available on this train.");
            return;
        }

        System.out.print("Enter passenger name: ");
        String passengerName = scanner.nextLine().trim();
        if (passengerName.isEmpty()) {
            System.out.println("Passenger name cannot be empty.");
            return;
        }

        int age = readInt("Enter passenger age: ");
        if (age <= 0 || age > 120) {
            System.out.println("Please enter a valid age.");
            return;
        }

        int pnr = nextPnr++;
        Booking booking = new Booking(pnr, passengerName, age, selectedTrain);
        bookings.add(booking);
        selectedTrain.availableSeats--;

        System.out.println("\nTicket booked successfully!");
        printBooking(booking);
    }

    private static void checkPnrStatus() {
        int pnr = readInt("Enter PNR number: ");
        Booking booking = findBooking(pnr);

        if (booking == null) {
            System.out.println("PNR not found. Please check the number.");
        } else {
            printBooking(booking);
        }
    }

    private static void cancelTicket() {
        int pnr = readInt("Enter PNR number to cancel: ");
        Booking booking = findBooking(pnr);

        if (booking == null) {
            System.out.println("Active booking not found for this PNR.");
            return;
        }

        bookings.remove(booking);
        booking.train.availableSeats++;
        System.out.println("Ticket cancelled successfully for PNR: " + pnr);
    }

    private static Train findTrain(int trainNumber) {
        for (Train train : trains) {
            if (train.trainNumber == trainNumber) {
                return train;
            }
        }
        return null;
    }

    private static Booking findBooking(int pnr) {
        for (Booking booking : bookings) {
            if (booking.pnr == pnr) {
                return booking;
            }
        }
        return null;
    }

    private static void printTrainHeader() {
        System.out.printf("%-12s %-24s %-15s %-15s %-10s %-10s%n",
                "Train No.", "Train Name", "From", "To", "Seats", "Fare");
        System.out.println("--------------------------------------------------------------------------------");
    }

    private static void printTrain(Train train) {
        System.out.printf("%-12d %-24s %-15s %-15s %-10d Rs.%-8.2f%n",
                train.trainNumber, train.trainName, train.source,
                train.destination, train.availableSeats, train.fare);
    }

    private static void printBooking(Booking booking) {
        System.out.println("\n----------- TICKET DETAILS -----------");
        System.out.println("PNR Number    : " + booking.pnr);
        System.out.println("Passenger     : " + booking.passengerName);
        System.out.println("Age           : " + booking.age);
        System.out.println("Train Number  : " + booking.train.trainNumber);
        System.out.println("Train Name    : " + booking.train.trainName);
        System.out.println("Route         : " + booking.train.source
                + " -> " + booking.train.destination);
        System.out.printf("Ticket Fare   : Rs. %.2f%n", booking.train.fare);
        System.out.println("Status        : CONFIRMED (demo)");
        System.out.println("--------------------------------------");
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static class Train {
        int trainNumber;
        String trainName;
        String source;
        String destination;
        int availableSeats;
        double fare;

        Train(int trainNumber, String trainName, String source, String destination,
              int availableSeats, double fare) {
            this.trainNumber = trainNumber;
            this.trainName = trainName;
            this.source = source;
            this.destination = destination;
            this.availableSeats = availableSeats;
            this.fare = fare;
        }
    }

    private static class Booking {
        int pnr;
        String passengerName;
        int age;
        Train train;

        Booking(int pnr, String passengerName, int age, Train train) {
            this.pnr = pnr;
            this.passengerName = passengerName;
            this.age = age;
            this.train = train;
        }
    }
}
