package Homework1;

public interface Bookable {
    boolean isBooked();
    void book() throws RoomUnavailableException;
    void cancelBooking();
}
