package Homework1;

public class RoomService extends HotelService {
    private int numberOfItems;

    public RoomService(String serviceId, String description, double baseCost, int numberOfItems) {
        super(serviceId, description, baseCost);
        this.numberOfItems = numberOfItems;
    }

    @Override
    public double calculateFinalCost() {
        return getBaseCost() * numberOfItems;
    }

    public int getNumberOfItems() {
        return numberOfItems;
    }

    public void completeSteps(char[] steps) {
        if (steps == null) {
            return;
        }
        int i = 0;
        while (i < steps.length) {
            steps[i] = 'X';
            i++;
        }
    }
    @Override
    public String toString() {
        return "RoomService: " + super.toString() + ", Number of items: " + numberOfItems + ", Final Cost: " + calculateFinalCost();
    }
}
