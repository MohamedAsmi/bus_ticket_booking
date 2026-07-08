import java.time.format.DateTimeFormatter;

public class K2534814TicketPrinter {
    private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public String buildTicket(K2534814Booking booking) {
        K2534814Fare fare = booking.calculateFare();
        return String.format(
                "---------------- BUS TICKET ----------------%n" +
                "Booking ID       : %d%n" +
                "Reservation Date : %s%n" +
                "NIC/Passport     : %s%n" +
                "Customer Name    : %s%n" +
                "Contact Number   : %s%n" +
                "Destination      : %s%n" +
                "Travel Date      : %s%n" +
                "Bus Type         : %s%n" +
                "Travel Type      : %s%n%n" +
                "Base Fare        : LKR %,.2f%n" +
                "Booking Fee      : LKR %,.2f%n" +
                "Tax and VAT      : LKR %,.2f%n" +
                "Total Fare       : LKR %,.2f%n" +
                "--------------------------------------------%n",
                booking.getBookingId(),
                booking.getReservationDate().format(DATE_TIME_FORMAT),
                booking.getCustomer().getIdentityNumber(),
                booking.getCustomer().getName(),
                booking.getCustomer().getContactNumber(),
                booking.getDestination().getRouteName(),
                booking.getTravelDate(),
                booking.getBusType().getDisplayName(),
                booking.getTravelType().getDisplayName(),
                fare.getBaseFare(),
                fare.getBookingFee(),
                fare.getTaxAndVat(),
                fare.getTotalFare());
    }
}
