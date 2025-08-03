package Homework1;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

public class Manager extends HotelStaff {
    public Manager(String staffId, String name, String department) {
        super(staffId, name, department);
    }
    @Override
    public void performDuties() {
        System.out.println(getName() + "Making sure everything is working.");
    }
    public Room getFirstAvailableRoom(Room[] rooms) {
        if (rooms == null || rooms.length == 0) {
            System.out.println("No rooms provided.");
            return null;
        }

        for (Room room : rooms) {
            if (room != null && room.isAvailable()) {
                return room;
            }
        }

        System.out.println("All rooms are occupied.");
        return null;
    }
    public void printBookedUsers(Room[] rooms, List<Booking> bookings) {
        if (rooms == null || rooms.length == 0) {
            System.out.println("No rooms provided.");
            return;
        }
        if (bookings == null || bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Room room : rooms) {
            if (room == null) continue;

            Booking matchedBooking = null;
            for (Booking booking : bookings) {
                if (booking.getRoom().equals(room)) {
                    matchedBooking = booking;
                    break;
                }
            }

            if (matchedBooking != null) {
                Guest guest = matchedBooking.getGuest();
                String fullName = guest.getFirstName() + " " + guest.getLastName();
                System.out.println("Room ID: " + room.getRoomId() + " booked by: " + fullName);
            }

        }
    }
    public void validateBookingDates(String[] checkInDates, String[] checkOutDates) throws InvalidBookingDatesException {
        if (checkInDates == null || checkOutDates == null) {
            throw new IllegalArgumentException("Date arrays cannot be null.");
        }
        if (checkInDates.length != checkOutDates.length) {
            throw new IllegalArgumentException("Check-in and check-out arrays must have the same length.");
        }

        for (int i = 0; i < checkInDates.length; i++) {
            try {
                LocalDate checkIn = LocalDate.parse(checkInDates[i]);
                LocalDate checkOut = LocalDate.parse(checkOutDates[i]);

                if (!checkOut.isAfter(checkIn)) {
                    throw new InvalidBookingDatesException(
                            "Invalid booking dates at index " + i + ": check-out date (" + checkOutDates[i] +
                                    ") is not after check-in date (" + checkInDates[i] + ")."
                    );
                }
            } catch (DateTimeParseException e) {
                throw new InvalidBookingDatesException(
                        "Invalid date format at index " + i + ": " + e.getMessage()
                );
            }
        }
    }
    public Room getEarliestUnbookedRoom(LocalDate startDate, List<Room> rooms) {
        if (startDate == null || rooms == null || rooms.isEmpty()) {
            return null;
        }

        for (Room room : rooms) {
            boolean isFree = true;
            Map<LocalDate, Boolean> occupancyMap = room.getOccupancyMap();

            for (int i = 0; i < 30; i++) {
                LocalDate date = startDate.plusDays(i);
                if (occupancyMap.getOrDefault(date, false)) {
                    isFree = false;
                    break;
                }
            }

            if (isFree) {
                return room;
            }
        }

        return null; // No unbooked room found
    }
    @Override
    public String toString() {
        return "Manager: " + super.toString();
    }
}
