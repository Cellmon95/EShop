public enum ProductStatus {
    AVAILABLE("Tillgänglig"),
    OUT_OF_STOCK("Ej Tillgänglig");

    private final String displayName;

    ProductStatus(String displayName) {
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
