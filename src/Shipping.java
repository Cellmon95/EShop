public enum Shipping {

    DHL("DHL"),
    SCHENKER("Schenker"),
    POSTNORD("Postnord");

    private final String displayName;

    Shipping(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
