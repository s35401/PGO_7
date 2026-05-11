public abstract class ShipmentOrder implements SummaryPrintable {
    private String orderNumber;
    private String customerName;
    private double distanceKm;
    private double baseFee;
    private boolean insured;
    protected double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }
    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        this.lastCalculatedPrice = price;
        printProcessingResult();
    }

    private void validateOrder() {
        if (orderNumber == null || orderNumber.isEmpty()) {
            throw new IllegalArgumentException("Numer zamówienia nie może być pusty.");
        }
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("Niepoprawna odległość.");
        }
    }
    protected void validateSpecificRules() {}

    private double applyInsurance(double price) {
        if (insured) {
            return price * 1.07; // +7%
        }
        return price;
    }
    protected double applyBusinessDiscount(double price) {
        return price;
    }

    private void printProcessingResult() {
        System.out.println("Zakończono przetwarzanie zamówienia: " + orderNumber);
    }

    @Override
    public String buildSummaryLine() {
        return "Zamówienie: " + orderNumber +
                " | Klient: " + customerName +
                " | Typ: " + getShipmentType() +
                " | Cena: " + String.format("%.2f", lastCalculatedPrice) + " PLN";
    }

    protected abstract double calculateBasePrice();
    protected abstract double calculateAdditionalFee();
    public abstract String getShipmentType();

    public double getDistanceKm() { return distanceKm; }
    public double getBaseFee() { return baseFee; }
}
