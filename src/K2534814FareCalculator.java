public abstract class K2534814FareCalculator {
    protected static final double BOOKING_FEE_RATE = 0.035;
    protected static final double TAX_RATE = 0.015;

    public abstract K2534814Fare calculate(K2534814Destination destination, K2534814BusType busType);

    protected K2534814Fare buildFare(double adjustedBaseFare) {
        double bookingFee = adjustedBaseFare * BOOKING_FEE_RATE;
        double taxAndVat = (adjustedBaseFare + bookingFee) * TAX_RATE;
        return new K2534814Fare(adjustedBaseFare, bookingFee, taxAndVat);
    }
}
