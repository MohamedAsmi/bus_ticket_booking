public class K2534814OneWayFareCalculator extends K2534814FareCalculator {
    @Override
    public K2534814Fare calculate(K2534814Destination destination, K2534814BusType busType) {
        return buildFare(destination.getBaseFare(busType));
    }
}
