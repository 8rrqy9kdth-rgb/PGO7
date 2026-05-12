public class InternationalShipment extends ShipmentOrder {
    private String destinationCountry;
    private boolean customsDocumentsRequired;
    private boolean expressDelivery;

    public InternationalShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String country, boolean customs, boolean express) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.destinationCountry = country;
        this.customsDocumentsRequired = customs;
        this.expressDelivery = express;
    }

    @Override protected double calculateBasePrice() { return baseFee + distanceKm * 2.10; }
    @Override protected void validateSpecificRules() {
        if (destinationCountry == null || destinationCountry.isEmpty()) throw new IllegalArgumentException();
    }
    @Override protected double calculateAdditionalFee() {
        return (customsDocumentsRequired ? 45.0 : 0.0) + (expressDelivery ? 80.0 : 0.0);
    }
    @Override protected double applyBusinessDiscount(double price) {
        return (!expressDelivery && distanceKm > 1000) ? price * 0.97 : price;
    }
    @Override public String getShipmentType() { return "International"; }
}

