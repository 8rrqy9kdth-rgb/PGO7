public class DomesticCourierShipment extends ShipmentOrder {
    private double packageWeightKg;
    private boolean weekendDelivery;

    public DomesticCourierShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, double weight, boolean weekend) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.packageWeightKg = weight;
        this.weekendDelivery = weekend;
    }

    @Override protected double calculateBasePrice() { return baseFee + distanceKm * 1.20; }
    @Override protected double calculateAdditionalFee() {
        return (packageWeightKg * 4.0) + (weekendDelivery ? 25.0 : 0.0);
    }
    @Override public String getShipmentType() { return "Domestic courier"; }
}
