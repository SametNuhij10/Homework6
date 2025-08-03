package Homework1;

import java.time.LocalDate;
import java.util.*;

public class Room {
    private String roomId;
    private String type;
    private int rate;
    private boolean isAvailable;
    List<Booking> bookings1;
    private Map<LocalDate, Boolean> occupancyMap = new HashMap<>();


    public Room(String standard, boolean b) {

    }

    public Room(String type, int rate) {
        this.roomId = UUID.randomUUID().toString();
        this.type = type;
        this.rate = rate;
        this.isAvailable = true;
    }

    public List<Booking> getBookings1() {
        return bookings1;
    }

    public void setBookings1(List<Booking> bookings1) {
        this.bookings1 = bookings1;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int Rate) {
        this.rate = Rate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }



    public boolean wasVacantForThreeOrMoreDays(boolean[] weeklyOccupancy) {
        if (weeklyOccupancy == null || weeklyOccupancy.length != 7) {
            throw new IllegalArgumentException("Week cannot have more than 7 days  ");
        }

        int consecutiveVacantDays = 0;
        for (boolean occupied : weeklyOccupancy) {
            if (!occupied) {
                consecutiveVacantDays++;
                if (consecutiveVacantDays >= 3) {
                    return true;
                }
            } else {
                consecutiveVacantDays = 0;
            }
        }
        return false;
    }
    private int capacity;

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public static List<Room> getRoomsAboveRate(List<Room> rooms, Double minRate) {
        List<Room> criteriaRooms = new ArrayList<>();
        if (rooms == null || minRate == null) {
            return criteriaRooms;
        }

        for (Room room : rooms) {
            if (room.getRate() > minRate) {
                criteriaRooms.add(room);
            }
        }
        return criteriaRooms;
    }
    public boolean isAvailable(LocalDate checkIn, LocalDate checkOut) {
        LocalDate date = checkIn;
        while (!date.isAfter(checkOut)) {
            if (occupancyMap.getOrDefault(date, false)) {
                return false;
            }
            date = date.plusDays(1);
        }
        return true;
    }
    public void bookDates(LocalDate checkIn, LocalDate checkOut) {
        LocalDate date = checkIn;
        while (!date.isAfter(checkOut)) {
            occupancyMap.put(date, true);
            date = date.plusDays(1);
        }
    }
    public void cancelBooking(LocalDate checkIn, LocalDate checkOut) {
        LocalDate date = checkIn;
        while (!date.isAfter(checkOut)) {
            occupancyMap.remove(date);
            date = date.plusDays(1);
        }
    }
    public Map<LocalDate, Boolean> getOccupancyMap() {
        return occupancyMap;
    }
    @Override
    public String toString() {
        return String.format("Room{ID='%s', Type='%s', Rate=$%d, Available=%s}",
                roomId, type, rate, isAvailable);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Room room = (Room) obj;
        return Objects.equals(roomId, room.roomId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomId);
    }


}
