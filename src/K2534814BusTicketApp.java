import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class K2534814BusTicketApp {
    private final Scanner scanner = new Scanner(System.in);
    private final K2534814BookingService bookingService = new K2534814BookingService();
    private final K2534814TicketPrinter ticketPrinter = new K2534814TicketPrinter();

    public static void main(String[] args) {
        new K2534814BusTicketApp().run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            try {
                int choice = readInt("Select option: ");
                switch (choice) {
                    case 1:
                        createBooking();
                        break;
                    case 2:
                        updateBooking();
                        break;
                    case 3:
                        deleteBooking();
                        break;
                    case 4:
                        searchBooking();
                        break;
                    case 5:
                        printTicket();
                        break;
                    case 6:
                        listBookings(bookingService.getAllBookings());
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException exception) {
                System.out.println("Error: " + exception.getMessage());
            } catch (IllegalStateException exception) {
                running = false;
            }
        }
        System.out.println("System closed.");
    }

    private void printMenu() {
        System.out.println("\n=== Colombo Intercity Bus Ticket Booking Counter ===");
        System.out.println("1. Create Booking");
        System.out.println("2. Update Booking");
        System.out.println("3. Delete Booking");
        System.out.println("4. Search Booking");
        System.out.println("5. Print Ticket");
        System.out.println("6. View All Bookings");
        System.out.println("0. Exit");
    }

    private void createBooking() {
        K2534814Booking booking = bookingService.createBooking(
                readCustomer(), readDestination(), readTravelDate(), readBusType(), readTravelType());
        System.out.println("Booking created successfully. Booking ID: " + booking.getBookingId());
        System.out.println(ticketPrinter.buildTicket(booking));
    }

    private void updateBooking() {
        int bookingId = readInt("Enter booking ID to update: ");
        boolean updated = bookingService.updateBooking(
                bookingId, readCustomer(), readDestination(), readTravelDate(), readBusType(), readTravelType());
        if (updated) {
            System.out.println("Booking updated successfully.");
        } else {
            System.out.println("Booking ID not found.");
        }
    }

    private void deleteBooking() {
        int bookingId = readInt("Enter booking ID to delete: ");
        if (bookingService.deleteBooking(bookingId)) {
            System.out.println("Booking deleted and seat released.");
        } else {
            System.out.println("Booking ID not found.");
        }
    }

    private void searchBooking() {
        System.out.println("1. Search by NIC/Passport");
        System.out.println("2. Filter by destination");
        int choice = readInt("Select search type: ");
        if (choice == 1) {
            listBookings(bookingService.searchByIdentityNumber(readText("Enter NIC/Passport: ")));
        } else if (choice == 2) {
            listBookings(bookingService.filterByDestination(readDestination()));
        } else {
            System.out.println("Invalid search type.");
        }
    }

    private void printTicket() {
        int bookingId = readInt("Enter booking ID: ");
        Optional<K2534814Booking> booking = bookingService.findById(bookingId);
        if (booking.isPresent()) {
            System.out.println(ticketPrinter.buildTicket(booking.get()));
        } else {
            System.out.println("Booking ID not found.");
        }
    }

    private void listBookings(List<K2534814Booking> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (K2534814Booking booking : bookings) {
            System.out.printf("ID: %d | %s | %s | %s | %s | %s%n",
                    booking.getBookingId(),
                    booking.getCustomer().getIdentityNumber(),
                    booking.getCustomer().getName(),
                    booking.getDestination().getRouteName(),
                    booking.getTravelDate(),
                    booking.getTravelType().getDisplayName());
        }
    }

    private K2534814Customer readCustomer() {
        String identityNumber = readText("Enter NIC/Passport: ");
        String name = readText("Enter customer name: ");
        String contact = readText("Enter contact number: ");
        return new K2534814Customer(identityNumber, name, contact);
    }

    private K2534814Destination readDestination() {
        System.out.println("1. Colombo -> Jaffna");
        System.out.println("2. Colombo -> Matara");
        System.out.println("3. Colombo -> Badulla");
        int choice = readInt("Select destination: ");
        switch (choice) {
            case 1:
                return K2534814Destination.JAFFNA;
            case 2:
                return K2534814Destination.MATARA;
            case 3:
                return K2534814Destination.BADULLA;
            default:
                throw new IllegalArgumentException("Invalid destination.");
        }
    }

    private K2534814BusType readBusType() {
        System.out.println("1. Standard Bus");
        System.out.println("2. Luxury Bus");
        int choice = readInt("Select bus type: ");
        switch (choice) {
            case 1:
                return K2534814BusType.STANDARD;
            case 2:
                return K2534814BusType.LUXURY;
            default:
                throw new IllegalArgumentException("Invalid bus type.");
        }
    }

    private K2534814TravelType readTravelType() {
        System.out.println("1. One-way");
        System.out.println("2. Return");
        int choice = readInt("Select travel type: ");
        switch (choice) {
            case 1:
                return K2534814TravelType.ONE_WAY;
            case 2:
                return K2534814TravelType.RETURN;
            default:
                throw new IllegalArgumentException("Invalid travel type.");
        }
    }

    private LocalDate readTravelDate() {
        String value = readText("Enter travel date (yyyy-mm-dd): ");
        try {
            return LocalDate.parse(value);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("Travel date must use yyyy-mm-dd format.");
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Input closed.");
        }
        return scanner.nextLine();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                throw new IllegalStateException("Input closed.");
            }
            String value = scanner.nextLine();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
