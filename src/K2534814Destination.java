public enum K2534814Destination {
    JAFFNA("Colombo -> Jaffna", 1600.00, 2500.00),
    MATARA("Colombo -> Matara", 800.00, 1200.00),
    BADULLA("Colombo -> Badulla", 1000.00, 1800.00);

    private final String routeName;
    private final double standardFare;
    private final double luxuryFare;

    K2534814Destination(String routeName, double standardFare, double luxuryFare) {
        this.routeName = routeName;
        this.standardFare = standardFare;
        this.luxuryFare = luxuryFare;
    }

    public String getRouteName() {
        return routeName;
    }

    public double getBaseFare(K2534814BusType busType) {
        if (busType == K2534814BusType.LUXURY) {
            return luxuryFare;
        }
        return standardFare;
    }
}
