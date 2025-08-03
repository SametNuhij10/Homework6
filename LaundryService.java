package Homework1;

public class LaundryService extends HotelService {
    private static final double WEIGHT_LIMIT = 20.0; // kg
    private double totalWeight;

    public LaundryService(String serviceId, String description, double baseCost) {
        super(serviceId, description, baseCost);
        this.totalWeight = 0;
    }

    public void checkWeightLimit(double[] itemWeights) {
        totalWeight = 0;
        for (double weight : itemWeights) {
            totalWeight += weight;
        }
        if (totalWeight > WEIGHT_LIMIT) {
            System.out.println("Warning: total laundry weight exceeds " + WEIGHT_LIMIT + " kg!");
        } else {
            System.out.println("Laundry weight is within the limit.");
        }
    }

    @Override
    public double calculateFinalCost() {
        return getBaseCost() * totalWeight;
    }

    @Override
    public String toString() {
        return "LaundryService: " + super.toString() + ", Total Weight: " + totalWeight + " kg, Final Cost: " + calculateFinalCost();
    }
}