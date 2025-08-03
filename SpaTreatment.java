package Homework1;

public class SpaTreatment extends HotelService implements Bookable {
    private int durationInMinutes;
    private boolean booked;

    public SpaTreatment(String serviceId, String description, double baseCost, int durationInMinutes) {
        super(serviceId, description, baseCost);
        this.durationInMinutes = durationInMinutes;
        this.booked = false;
    }

    @Override
    public double calculateFinalCost() {
        return getBaseCost() + (durationInMinutes * 0.5);
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    @Override
    public boolean isBooked() {
        return booked;
    }

    @Override
    public void book() throws RoomUnavailableException {
        if (booked) {
            throw new RoomUnavailableException("SpaTreatment " + getServiceId() + " is already booked.");
        }
        booked = true;
    }

    @Override
    public void cancelBooking() {
        booked = false;
    }

    @Override
    public String toString() {
        return "SpaTreatment: " + super.toString() + ", Duration: " + durationInMinutes + " mins, Booked: " + booked + ", Final Cost: " + calculateFinalCost();
    }
}