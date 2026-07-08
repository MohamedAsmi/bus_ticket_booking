public class K2534814Fare {
    private final double baseFare;
    private final double bookingFee;
    private final double taxAndVat;
    private final double totalFare;

    public K2534814Fare(double baseFare, double bookingFee, double taxAndVat) {
        this.baseFare = baseFare;
        this.bookingFee = bookingFee;
        this.taxAndVat = taxAndVat;
        this.totalFare = baseFare + bookingFee + taxAndVat;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public double getBookingFee() {
        return bookingFee;
    }

    public double getTaxAndVat() {
        return taxAndVat;
    }

    public double getTotalFare() {
        return totalFare;
    }
}
