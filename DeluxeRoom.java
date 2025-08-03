package Homework1;

public class DeluxeRoom extends Room {

    public DeluxeRoom(String type, int rate, int capacity) {
        super(type, rate);
        setCapacity(capacity);
    }
    public boolean hasOccupancyViolation(int[] occupancyPerNight) {
        if (occupancyPerNight == null || occupancyPerNight.length == 0) {
            throw new IllegalArgumentException("Occupancy array cannot be null or empty.");
        }

        int capacity = getCapacity();

        for (int i = 0; i < occupancyPerNight.length; i++) {
            if (occupancyPerNight[i] > capacity) {
                System.out.println("Violation on night " + (i + 1) + ": "
                        + occupancyPerNight[i] + " people > capacity " + capacity);
                return true;
            }
        }

        return false;
    }
}
