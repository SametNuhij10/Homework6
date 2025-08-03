package Homework1;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Hotel {
    private String name;
    private List<Room> rooms;
    private List<Booking> bookings;
    public Set<Guest> registeredGuests;
    private Map<String, Booking> bookings1;
    private List<HotelStaff> staffList = new ArrayList<>();


    public Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.registeredGuests = new HashSet<>();
        this.bookings1 = new HashMap<>();
    }

    public Hotel() {
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.registeredGuests = new HashSet<>();
        this.bookings1 = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public void addRoom(Room room) {
        if (room != null && !rooms.contains(room)) {
            rooms.add(room);
        }
    }

    public Set<Guest> getRegisteredGuests() {
        return registeredGuests;
    }

    public void setRegisteredGuests(Set<Guest> registeredGuests) {
        this.registeredGuests = registeredGuests;
    }

    public Map<String, Booking> getBookings1() {
        return bookings1;
    }

    public void setBookings1(Map<String, Booking> bookings1) {
        this.bookings1 = bookings1;
    }

    public boolean registerGuests(Guest guest) {
        if (guest == null) {
            System.out.println("Cannot register a guest without a name");
            return false;
        }
        boolean added = registeredGuests.add(guest);
        if (added) {
            System.out.println("Guest registered: " + guest.getFirstName());
        } else {
            System.out.println("Guest is already registered: " + guest.getFirstName());
        }
        return added;
    }
    /*
    public Map<HotelStaff, Integer> getStaffTaskCounts() {
        Map<HotelStaff, Integer> taskCounts = new HashMap<>();
        for (HotelStaff staff : staffList) {
            taskCounts.put(staff, staff.getTasksCompleted());
        }
        return taskCounts;
    }

     */
    /*
    public String getMostFrequentRoomTypeBooked() {
        if (bookings == null || bookings.isEmpty()) {
            return "No bookings";
        }

        Map<String, Integer> roomTypeCount = new HashMap<>();

        for (Booking booking : bookings) {
            String roomType = booking.getRoom().getType();
            if (roomTypeCount.containsKey(roomType)) {
                roomTypeCount.put(roomType, roomTypeCount.get(roomType) + 1);
            } else {
                roomTypeCount.put(roomType, 1);
            }
        }

        String mostFrequent = null;
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : roomTypeCount.entrySet()) {
            if (entry.getValue() > maxCount) {
                mostFrequent = entry.getKey();
                maxCount = entry.getValue();
            }
        }

        return mostFrequent;
    }

     */

    public int getTotalNumberOfGuests() {
        return registeredGuests.size();
    }

    /*public List<String> getAllGuestNames() {
        List<String> guestNames = new ArrayList<>();
        for (Guest guest : registeredGuests) {
            guestNames.add(guest.getFirstName() + " " + guest.getLastName());
        }
        return guestNames;
    }
     */
   /* public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Booking booking : bookings) {
            totalRevenue += booking.calculateTotalCost();
        }
        return totalRevenue;
    }

    */

    public List<Room> getRooms() {
        return List.copyOf(rooms);
    }

    public List<Booking> getBookings() {
        return List.copyOf(bookings);
    }

    private boolean isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut) {
        for (Booking booking : bookings) {
            if (booking.getRoom().equals(room)) {
                if (!(checkOut.isBefore(booking.getCheckInDate()) || checkIn.isAfter(booking.getCheckOutDate()))) {
                    return false;
                }
            }
        }
        return true;
    }

    public void makeBooking1(Booking booking) {
        if (booking != null) {
            bookings1.put(booking.getBookingId(), booking);
        }
    }

    public Booking getBookingById(String bookingId) {
        return bookings1.get(bookingId);
    }

    public boolean makeBooking(Room room, Guest guest, LocalDate checkIn, LocalDate checkOut) {
        if (room == null || guest == null || checkIn == null || checkOut == null) {
            return false;
        }
        if (!rooms.contains(room)) {
            return false;
        }
        if (checkOut.isBefore(checkIn) || checkOut.isEqual(checkIn)) {
            return false;
        }
        if (!isRoomAvailable(room, checkIn, checkOut)) {
            return false;
        }

        Booking booking = new Booking(room, guest, checkIn, checkOut);
        bookings.add(booking);
        room.setAvailable(false);
        makeBooking1(booking);
        return true;
    }

    public boolean cancelBooking(String bookingId) {
        Booking toRemove = null;
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(bookingId)) {
                toRemove = booking;
                break;
            }
        }

        if (toRemove != null) {
            bookings.remove(toRemove);

            Room room = toRemove.getRoom();
            boolean roomStillBooked = false;
            for (Booking booking : bookings) {
                if (booking.getRoom().equals(room)) {
                    roomStillBooked = true;
                    break;
                }
            }

            if (!roomStillBooked) {
                room.setAvailable(true);
            }

            bookings1.remove(bookingId);
            return true;
        }

        return false;
    }

    public void printBookedRoomsForUser(Guest user) {
        if (user == null || user.getGuestId() == null) {
            System.out.println("Invalid user.");
            return;
        }

        System.out.println("Rooms booked by user: " + user.getFirstName() + " " + user.getLastName());

        for (Booking booking : bookings) {
            if (booking.getGuest().getGuestId().equals(user.getGuestId())) {
                System.out.println(booking.getRoom());
            }
        }
    }

    public void printRoomsWithInvalidPricing(Room[] roomsArray) {
        if (roomsArray == null || roomsArray.length == 0) {
            System.out.println("No rooms provided.");
            return;
        }

        boolean foundInvalid = false;
        for (Room room : roomsArray) {
            if (room != null && room.getRate() <= 0) {
                System.out.println("Room with invalid pricing: " + room.getRoomId() + ", Rate: " + room.getRate());
                foundInvalid = true;
            }
        }

        if (!foundInvalid) {
            System.out.println("No rooms with zero or negative pricing found.");
        }
    }

    public void checkRoomCapacities(Room[] roomsArray, int maxCapacity) throws RoomCapacityExceededException {
        if (roomsArray == null || roomsArray.length == 0) {
            System.out.println("No rooms provided.");
            return;
        }

        for (Room room : roomsArray) {
            if (room != null) {
                int capacity = room.getCapacity();
                if (capacity > maxCapacity) {
                    throw new RoomCapacityExceededException(
                            "Room ID " + room.getRoomId() + " exceeds max capacity. Capacity: " + capacity + ", Max allowed: " + maxCapacity
                    );
                }
            }
        }
    }

    public void checkForDuplicateGuestBookings(Room[] roomsArray) throws DuplicateGuestBookingException {
        if (roomsArray == null || roomsArray.length == 0) {
            System.out.println("No rooms provided.");
            return;
        }

        Set<String> seenGuestIds = new HashSet<>();

        for (Room room : roomsArray) {
            if (room == null) continue;

            for (Booking booking : bookings) {
                if (booking.getRoom().equals(room)) {
                    String guestId = booking.getGuest().getGuestId();
                    if (seenGuestIds.contains(guestId)) {
                        throw new DuplicateGuestBookingException("Duplicate booking found for guest ID: " + guestId);
                    }
                    seenGuestIds.add(guestId);
                    break;
                }
            }
        }

        System.out.println("No duplicate guest bookings found.");
    }

   /* public List<Room> getAllAvailableRooms() {
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

    */
    //Streams
   public List<Room> getAllAvailableRooms() {
       return rooms.stream()
               .filter(Room::isAvailable)
               .collect(Collectors.toList());
   }
    public List<Room> getRoomsAboveRate(Double minRate) {
        return rooms.stream()
                .filter(room -> room.getRate() > minRate)
                .collect(Collectors.toList());
    }
    public List<String> getAllGuestNames() {
        return registeredGuests.stream()
                .map(guest -> guest.getFirstName() + " " + guest.getLastName())
                .collect(Collectors.toList());
    }
    public long countBookingsForGuest(Guest guest) {
        return bookings.stream()
                .filter(booking -> booking.getGuest().equals(guest))
                .count();
    }
    public double calculateTotalRevenue() {
        return bookings.stream()
                .mapToDouble(Booking::calculateTotalCost)
                .sum();
    }
    public Optional<Room> getMostExpensiveRoom() {
        return rooms.stream()
                .max(Comparator.comparingDouble(Room::getRate));
    }
    public boolean isAnyRoomAvailable() {
        return rooms.stream()
                .anyMatch(Room::isAvailable);
    }
    public Map<Guest, List<Booking>> getBookingsByGuest() {
        return bookings.stream()
                .collect(Collectors.groupingBy(Booking::getGuest));
    }
    public String getMostFrequentRoomTypeBooked() {
        return bookings.stream()
                .collect(Collectors.groupingBy(b -> b.getRoom().getType(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No bookings");
    }
    public Set<Guest> getGuestsWithMultipleBookings() {
        return bookings.stream()
                .collect(Collectors.groupingBy(Booking::getGuest, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
    }
    public List<Room> getAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        return rooms.stream()
                .filter(room -> room.getBookings1().stream()
                        .noneMatch(booking ->
                                !(checkOut.isBefore(booking.getCheckInDate()) ||
                                        checkIn.isAfter(booking.getCheckOutDate().minusDays(1)))
                        )
                )
                .collect(Collectors.toList());
    }
    public Map<HotelStaff, Integer> getStaffTaskCounts() {
        return staffList.stream()
                .collect(Collectors.toMap(
                        staff -> staff,
                        HotelStaff::getTasksCompleted
                ));
    }
    public Map<String, Double> getRevenueByRoomType() {
        return bookings.stream()
                .collect(Collectors.groupingBy(
                        booking -> booking.getRoom().getType(),
                        Collectors.summingDouble(Booking::calculateTotalCost)
                ));
    }


    /*
    public List<Room> getAvailableRoom(LocalDate checkIn, LocalDate checkOut) {
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            boolean isAvailable = true;

            for (Booking booking : room.getBookings1()) {
                LocalDate existingCheckIn = booking.getCheckInDate();
                LocalDate existingCheckOut = booking.getCheckOutDate();

                if (!(checkOut.isBefore(existingCheckIn) || checkIn.isAfter(existingCheckOut.minusDays(1)))) {
                    isAvailable = false;
                    break;
                }
            }
            if (isAvailable) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

     */
    /*
    public Set<Guest> getGuestsWithMultipleBookings() {
        Set<Guest> result = new HashSet<>();

        Map<Guest, List<Booking>> bookingsByGuest = getBookingsByGuest();

        for (Map.Entry<Guest, List<Booking>> entry : bookingsByGuest.entrySet()) {
            if (entry.getValue().size() > 1) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

     */
    /*
    public Map<Guest, List<Booking>> getBookingsByGuest() {
        Map<Guest, List<Booking>> bookingsByGuest = new HashMap<>();

        for (Room room : rooms) {
            if (room.getBookings1() != null) {
                for (Booking booking : room.getBookings1()) {
                    Guest guest = booking.getGuest();

                    bookingsByGuest.computeIfAbsent(guest, k -> new ArrayList<>());
                    bookingsByGuest.get(guest).add(booking);
                }
            }
        }
        return bookingsByGuest;
    }

     */
    public List<Room> getRoomsWithNoBookings() {
        List<Room> roomsWithNoBookings = new ArrayList<>();

        for (Room room : rooms) {
            if (room.getBookings1() == null || room.getBookings1().isEmpty()) {
                roomsWithNoBookings.add(room);
            }
        }

        return roomsWithNoBookings;
    }

    public List<Room> getRoomsByType(String roomType) {
        List<Room> sameRooms = new ArrayList<>();
        for(Room room : rooms) {
            String type = room.getType();
            if(type != null && type.equalsIgnoreCase(roomType)) {
                sameRooms.add(room);
            }
        }
        return sameRooms;
    }
    public void displayRooms() {
        System.out.println("Rooms in hotel '" + name + "':");
        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    public void displayBookings() {
        System.out.println("Bookings in hotel '" + name + "':");
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }


}
