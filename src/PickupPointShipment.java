public class PickupPointShipment extends ShipmentOrder {
    private String lockerSize;
    private boolean fragile;

    public PickupPointShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String size, boolean fragile) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.lockerSize = size;
        this.fragile = fragile;
    }

    @Override protected double calculateBasePrice() { return baseFee + distanceKm * 0.75; }
    @Override protected void validateSpecificRules() {
        if (!java.util.List.of("S", "M", "L").contains(lockerSize)) throw new IllegalArgumentException();
    }
    @Override protected double calculateAdditionalFee() {
        double fee = switch(lockerSize) { case "S"->5.0; case "M"->10.0; case "L"->18.0; default->0; };
        return fee + (fragile ? 12.0 : 0.0);
    }
    @Override public String getShipmentType() { return "Pickup point"; }
}

