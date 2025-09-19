public enum OrderStatus {
    PROCESSING("Hanteras"),
    SHIPPED("Skickad"),
    CANCELLED("Avbruten"),
    DELIVERED("Lämnad");

    private final String displayName;

    OrderStatus(String displayName) {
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
