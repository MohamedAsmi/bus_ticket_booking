public enum K2534814TravelType {
    ONE_WAY("One-way"),
    RETURN("Return");

    private final String displayName;

    K2534814TravelType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
