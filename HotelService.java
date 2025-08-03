package Homework1;

public abstract class HotelService implements Chargeable {
    private String serviceId;
    private String description;
    private double baseCost;

    public HotelService(String serviceId, String description, double baseCost) {
        this.serviceId = serviceId;
        this.description = description;
        this.baseCost = baseCost;
    }


    public abstract double calculateFinalCost();

    @Override
    public double getCost() {
        return calculateFinalCost();
    }

    public String getServiceId() {
        return serviceId;
    }

    public String getDescription() {
        return description;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setBaseCost(double baseCost) {
        this.baseCost = baseCost;
    }
    public void validateDiscountCodes(char[] codes) {
        if (codes == null) {
            System.out.println("No discount codes provided.");
            return;
        }

        for (char code : codes) {
            if (code < 'A' || code > 'Z') {
                System.out.println("Invalid discount code: '" + code + "'");
            }
        }
    }
    public static void applyDiscounts(double[] costs, char[] discountTiers) {
        if (costs == null || discountTiers == null) {
            System.out.println("Costs or discount tiers cannot be null.");
            return;
        }

        for (int i = 0; i < costs.length; i++) {
            double originalCost = costs[i];
            char tier = discountTiers[i];
            double finalCost;

            switch (tier) {
                case 'A':
                    finalCost = originalCost * 0.90;
                    break;
                case 'B':
                    finalCost = originalCost * 0.85;
                    break;
                case 'C':
                    finalCost = originalCost * 0.80;
                    break;
                default:
                    System.out.println("Unrecognized discount tier '" + tier + "' at index " + i + ". No discount applied.");
                    finalCost = originalCost;
                    break;
            }
            System.out.printf("Original cost: $%.2f, Tier: %c, Final cost after discount: $%.2f%n", originalCost, tier, finalCost);
        }
    }
    @Override
    public String toString() {
        return "Service ID: " + serviceId + ", Description: " + description + ", Base Cost: " + baseCost;
    }
}