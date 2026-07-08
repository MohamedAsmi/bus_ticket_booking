import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class K2534814BookingService {
    private final List<K2534814Booking> bookings = new ArrayList<>();
    private int nextBookingId = 1;

    public K2534814Booking createBooking(K2534814Customer customer, K2534814Destination destination,
                                          LocalDate travelDate, K2534814BusType busType,
                                          K2534814TravelType travelType) {
        validateUniqueSeat(0, customer.getIdentityNumber(), destination, travelDate);
        K2534814Booking booking = new K2534814Booking(nextBookingId++, customer, destination, travelDate, busType, travelType);
        bookings.add(booking);
        return booking;
    }

    public boolean updateBooking(int bookingId, K2534814Customer customer, K2534814Destination destination,
                                 LocalDate travelDate, K2534814BusType busType, K2534814TravelType travelType) {
        Optional<K2534814Booking> existingBooking = findById(bookingId);
        if (!existingBooking.isPresent()) {
            return false;
        }
        validateUniqueSeat(bookingId, customer.getIdentityNumber(), destination, travelDate);
        existingBooking.get().update(customer, destination, travelDate, busType, travelType);
        return true;
    }

    public boolean deleteBooking(int bookingId) {
        return bookings.removeIf(booking -> booking.getBookingId() == bookingId);
    }

    public Optional<K2534814Booking> findById(int bookingId) {
        return bookings.stream()
                .filter(booking -> booking.getBookingId() == bookingId)
                .findFirst();
    }

    public List<K2534814Booking> searchByIdentityNumber(String identityNumber) {
        String normalizedIdentity = identityNumber.trim().toUpperCase();
        return bookings.stream()
                .filter(booking -> booking.getCustomer().getIdentityNumber().equals(normalizedIdentity))
                .collect(Collectors.toList());
    }

    public List<K2534814Booking> filterByDestination(K2534814Destination destination) {
        return bookings.stream()
                .filter(booking -> booking.getDestination() == destination)
                .collect(Collectors.toList());
    }

    public List<K2534814Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }

    private void validateUniqueSeat(int ignoredBookingId, String identityNumber, K2534814Destination destination,
                                    LocalDate travelDate) {
        boolean duplicateExists = bookings.stream().anyMatch(booking ->
                booking.getBookingId() != ignoredBookingId
                        && booking.getCustomer().getIdentityNumber().equals(identityNumber)
                        && booking.getDestination() == destination
                        && booking.getTravelDate().equals(travelDate));

        if (duplicateExists) {
            throw new IllegalArgumentException("This customer already has a seat for the same route on the same day.");
        }
    }
}
