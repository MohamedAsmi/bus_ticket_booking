public class K2534814ReturnFareCalculator extends K2534814FareCalculator {
    private static final double RETURN_DISCOUNT_RATE = 0.05;

    @Override
    public K2534814Fare calculate(K2534814Destination destination, K2534814BusType busType) {
        double doubledFare = destination.getBaseFare(busType) * 2;
        double discountedFare = doubledFare - (doubledFare * RETURN_DISCOUNT_RATE);
        return buildFare(discountedFare);
    }
}
