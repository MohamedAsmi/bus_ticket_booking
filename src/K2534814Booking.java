import java.time.LocalDate;
import java.time.LocalDateTime;

public class K2534814Booking {
    private final int bookingId;
    private K2534814Customer customer;
    private K2534814Destination destination;
    private LocalDate travelDate;
    private K2534814BusType busType;
    private K2534814TravelType travelType;
    private final LocalDateTime reservationDate;

    public K2534814Booking(int bookingId, K2534814Customer customer, K2534814Destination destination,
                            LocalDate travelDate, K2534814BusType busType, K2534814TravelType travelType) {
        this.bookingId = bookingId;
        this.reservationDate = LocalDateTime.now();
        update(customer, destination, travelDate, busType, travelType);
    }

    public void update(K2534814Customer customer, K2534814Destination destination, LocalDate travelDate,
                       K2534814BusType busType, K2534814TravelType travelType) {
        if (customer == null || destination == null || travelDate == null || busType == null || travelType == null) {
            throw new IllegalArgumentException("Booking details cannot be empty.");
        }
        this.customer = customer;
        this.destination = destination;
        this.travelDate = travelDate;
        this.busType = busType;
        this.travelType = travelType;
    }

    public K2534814Fare calculateFare() {
        K2534814FareCalculator calculator;
        if (travelType == K2534814TravelType.RETURN) {
            calculator = new K2534814ReturnFareCalculator();
        } else {
            calculator = new K2534814OneWayFareCalculator();
        }
        return calculator.calculate(destination, busType);
    }

    public int getBookingId() {
        return bookingId;
    }

    public K2534814Customer getCustomer() {
        return customer;
    }

    public K2534814Destination getDestination() {
        return destination;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public K2534814BusType getBusType() {
        return busType;
    }

    public K2534814TravelType getTravelType() {
        return travelType;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }
}
