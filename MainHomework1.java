package Homework1;

import java.time.LocalDate;
import java.util.*;

public class MainHomework1 {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Tetove");

        Room room1 = new Room("Standard", 100);
        Room room2 = new Room("Deluxe", 150);
        Room room3 = new Room("Suite", 250);
        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);

        Guest guest1 = new Guest("John", "Doe", "john.doe@example.com");
        Guest guest2 = new Guest("Jane", "Smith", "jane.smith@example.com");

        boolean booked1 = hotel.makeBooking(room1, guest1,
                LocalDate.of(2025, 7, 10), LocalDate.of(2025, 7, 15));

        boolean booked2 = hotel.makeBooking(room2, guest2,
                LocalDate.of(2025, 7, 12), LocalDate.of(2025, 7, 14));

        System.out.println("\nBooking 1 successful? " + booked1);
        System.out.println("Booking 2 successful? " + booked2);

        System.out.println("\n--- Current Rooms ---");
        hotel.displayRooms();

        System.out.println("\n--- Current Bookings ---");
        hotel.displayBookings();

        if (!hotel.getBookings().isEmpty()) {
            String bookingIdToCancel = hotel.getBookings().get(0).getBookingId();
            boolean cancelled = hotel.cancelBooking(bookingIdToCancel);
            System.out.println("\nCancellation of booking " + bookingIdToCancel + " successful? " + cancelled);
        }

        System.out.println("\n--- Updated Rooms ---");
        hotel.displayRooms();

        System.out.println("\n--- Updated Bookings ---");
        hotel.displayBookings();
        Room[] rooms = hotel.getRooms().toArray(new Room[0]);
        try {
            hotel.checkRoomCapacities(rooms, 4);
        } catch (RoomCapacityExceededException e) {
            System.out.println("Capacity error: " + e.getMessage());
        }
        try {
            Room[] myRoomsArray = new Room[0];
            hotel.checkForDuplicateGuestBookings(myRoomsArray);
        } catch (DuplicateGuestBookingException e) {
            System.err.println(e.getMessage());
        }
        StandardRoom room = new StandardRoom("Standard", 100);
        char[] discounts = {'A', 'B', 'Z'};
        room.applyDiscountCodes(discounts);
        DeluxeRoom deluxeRoom = new DeluxeRoom("Deluxe", 150, 3);
        int[] peoplePerNight = {2, 3, 4, 2};

        boolean violation = deluxeRoom.hasOccupancyViolation(peoplePerNight);

        if (violation) {
            System.out.println("Occupancy violation found.");
        } else {
            System.out.println("All nights within capacity.");
        }
        Room room5 = new Room("Standard", 100);

        boolean[] weeklyOccupancy = {true, false, false, false, true, true, false};

        boolean wasVacant = room.wasVacantForThreeOrMoreDays(weeklyOccupancy);

        if (wasVacant) {
            System.out.println("Room was vacant for 3 or more consecutive days.");
        } else {
            System.out.println("Room was not vacant for 3 or more consecutive days.");
        }
        User user = new User("Alice", "Manager");
        char[] template = {'W', 'e', 'l', 'c', 'o', 'm', 'e', ' ', '*', '*', '*', '!'};

        String message = user.printGreetingFromTemplate(template);
        System.out.println(message);
        Hotel hotelT = new Hotel("Grand Palace");

        Guest guest = new Guest("John", "Doe", "john.doe@example.com");

        Room room10 = new Room("Standard", 100);
        Room room20 = new Room("Deluxe", 200);

        hotel.addRoom(room1);
        hotel.addRoom(room2);

        hotel.makeBooking(room1, guest, LocalDate.of(2025, 7, 20), LocalDate.of(2025, 7, 23));
        hotel.makeBooking(room2, guest, LocalDate.of(2025, 8, 1), LocalDate.of(2025, 8, 3));

        hotel.printBookedRoomsForUser(guest);

        Room room19 = new Room("Standard", 100);
        Room room29 = new Room("Standard", -50);
        Room room39 = new Room("Standard", 0);
        Room[] rooms1 = {room19, room29, room39};
        Hotel hotelT2 = new Hotel("Grand Palace");
        hotel.printRoomsWithInvalidPricing(rooms);

        Hotel hotelTet = new Hotel();

        hotelTet.addRoom(new Room("standard", true));
        hotelTet.addRoom(new Room("deluxe", false));
        hotelTet.addRoom(new Room("standard", true));
        hotelTet.addRoom(new Room("deluxe", true));
        hotelTet.addRoom(new Room("standard", false));

        List<Room> availableRooms = hotelTet.getAllAvailableRooms();
        System.out.println("Available rooms:");
        for (Room allrooms : availableRooms) {
            System.out.println("- " + room.getType());
        }

        List<Room> standardRooms = hotelTet.getRoomsByType("standard");
        System.out.println("\nRooms of type 'standard':");
        for (Room allrooms : standardRooms) {
            System.out.println("- " + room.getType());
        }
        Hotel hotelTetova = new Hotel("Grand Palace");
        hotelTetova.registerGuests(new Guest("John", "Doe", "john.doe@example.com"));
        hotelTetova.registerGuests(new Guest("Alice", "Doe", "Alice.doe@example.com"));
        boolean addedDuplicate = hotelTetova.registerGuests(new Guest("John", "Doe", "john.doe@example.com"));

        System.out.println("Duplicate guest added? " + addedDuplicate);
        System.out.println("Total unique guests: " + hotelTetova.getTotalNumberOfGuests());
        //Homework4
        Hotel hotelKey = new Hotel("Grand Java Hotel");

        Room room1001 = new Room("Standard", 100);
        room1.setCapacity(2);
        Room room1002 = new Room("Deluxe", 200);
        room2.setCapacity(3);
        Room room1003 = new Room("Suite", 300);
        room3.setCapacity(4);
        Room room4 = new Room("Standard", 100);
        room4.setCapacity(2);

        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);
        hotel.addRoom(room4);

        Guest guest1000 = new Guest("Alice", "Johnson", "alice@example.com");
        Guest guest2000 = new Guest("Bob", "Smith", "bob@example.com");
        Guest guest3000 = new Guest("Charlie", "Brown", "charlie@example.com");

        hotel.registerGuests(guest1000);
        hotel.registerGuests(guest2000);
        hotel.registerGuests(guest3000);

        hotel.makeBooking(room1, guest1000, LocalDate.of(2025, 7, 21), LocalDate.of(2025, 7, 24));
        hotel.makeBooking(room2, guest2000, LocalDate.of(2025, 7, 22), LocalDate.of(2025, 7, 25));
        hotel.makeBooking(room3, guest1000, LocalDate.of(2025, 7, 26), LocalDate.of(2025, 7, 28)); // Guest1 second booking
        hotel.makeBooking(room4, guest3000, LocalDate.of(2025, 7, 21), LocalDate.of(2025, 7, 22));

        System.out.println("\nAll Available Rooms:");
        for (Room r : hotel.getAllAvailableRooms()) {
            System.out.println(r);
        }

        System.out.println("\nRooms of type 'Standard':");
        for (Room r : hotel.getRoomsByType("Standard")) {
            System.out.println(r);
        }

        System.out.println("\nBooking by ID (example):");
        Booking exampleBooking = hotel.getBookings().get(0);
        System.out.println(hotel.getBookingById(exampleBooking.getBookingId()));

        System.out.println("\nAll Guest Names:");
        hotel.getAllGuestNames().forEach(System.out::println);

        System.out.println("\nTotal Revenue: $" + hotel.calculateTotalRevenue());

        System.out.println("\nMost Frequently Booked Room Type: " + hotel.getMostFrequentRoomTypeBooked());

        System.out.println("\nGuests With Multiple Bookings:");
        for (Guest g : hotel.getGuestsWithMultipleBookings()) {
            System.out.println(g);
        }

        System.out.println("\nRoom Occupancy Map for Room1:");
        System.out.println(room1.getOccupancyMap());

        FrontDeskStaff staff1 = new FrontDeskStaff("S01","Elena");
        FrontDeskStaff staff2 = new FrontDeskStaff("S02","James");

        staff1.completeTask();
        staff1.completeTask();
        staff2.completeTask();

        Map<HotelStaff, Integer> staffPerformance = new HashMap<>();
        staffPerformance.put(staff1, staff1.getTasksCompleted());
        staffPerformance.put(staff2, staff2.getTasksCompleted());

        System.out.println("\nStaff Performance:");
        for (Map.Entry<HotelStaff, Integer> entry : staffPerformance.entrySet()) {
            System.out.println(entry.getKey().getName() + ": " + entry.getValue() + " tasks completed");
        }
        try {
            HotelHM2 hotel1 = new HotelHM2();

            RoomService rooms10 = new RoomService("RS001", "Dinner Delivery", 10, 3);
            SpaTreatment spa = new SpaTreatment("SP001", "Full Body Massage", 20, 60);

            hotel1.addService(rooms10);
            hotel1.addService(spa);

            FrontDeskStaff frontDesk = new FrontDeskStaff("STF001", "Anna");
            HousekeepingStaff cleaner = new HousekeepingStaff("STF002", "John");

            hotel1.addStaff(frontDesk);
            hotel1.addStaff(cleaner);

            spa.book();

            for (HotelStaff s : hotel1.getStaffList()) {
                s.performDuties();
            }

            hotel1.showAllServices();
            hotel1.showAllStaff();

            System.out.println("Total Charges: $" + hotel1.calculateTotalCharges());

            frontDesk.greet();
            frontDesk.greet("Mr. Smith");

        } catch (RoomUnavailableException e) {
            System.out.println("Booking error: " + e.getMessage());
        }
        Manager manager = new Manager("S001", "Alice", "Management");

        String[] checkIns = {"2025-08-10", "2025-08-15"};
        String[] checkOuts = {"2025-08-12", "2025-08-14"}; // second one invalid: 14th not after 15th

        try {
            manager.validateBookingDates(checkIns, checkOuts);
        } catch (InvalidBookingDatesException e) {
            System.out.println("Booking date error: " + e.getMessage());
        }
        RoomService rs = new RoomService("1", "Cleaning", 30.0, 2);
        char[] steps = {'-', 'P', 'C'};

        rs.completeSteps(steps);

        System.out.println(steps);

        LaundryService laundryService = new LaundryService("LS001", "Laundry Service", 10.0);

        double[] itemWeights = {5.5, 7.0, 9.0};

        laundryService.checkWeightLimit(itemWeights);

        HotelStaff manager1 = new Manager("S001", "Alice", "Management");

        int []priorities ={3,2,1};
        int highestPriorityIndex= manager.getHighestPriorityTaskIndex(priorities);
        System.out.println("The highest priority task is at index: " + highestPriorityIndex);

        Room room900 = new Room("Standard", 100);
        room900.setAvailable(false);

        Room room901 = new Room("Deluxe", 150);
        room901.setAvailable(true);

        Room room902 = new Room("Suite", 200);
        room902.setAvailable(false);

        Room[] rooms90 = { room900, room901, room902 };

        Manager manger = new Manager("S001", "Alice", "Management");

        Room availableRoom= manger.getFirstAvailableRoom(rooms);
        if (availableRoom != null) {
            System.out.println("First available room: " + availableRoom.getRoomId());
        }
        char[] roomStatuses={'C','D','d','c'};
        HousekeepingStaff house =new HousekeepingStaff("S002", "John");

        int roomsNeedingCleaning = HousekeepingStaff.countRoomsNeedingCleaning(roomStatuses);
        System.out.println("Number of rooms needing cleaning: " + roomsNeedingCleaning);

        String [] complaints={"wifi", "Noise", "billing", "food", null, "cleanliness"};

        FrontDeskStaff frontDesk = new FrontDeskStaff("S002", "John");

        frontDesk.handleComplaints(complaints);

        double[] costs={100.0, 200.0,300.0};
        char [] discountTiers={'A','B','C'};
        HotelService.applyDiscounts(costs, discountTiers);

        Room room101 = new Room("Standard", 100);
        Room room102 = new Room("Deluxe", 150);
        Room room103 = new Room("Suite", 200);
        Room[] rooms2= { room101, room102, room103 };

        Guest guest10000 =new Guest("Alice", "Smith", "alicesmith@gmail.com");
        Guest guest10001 =new Guest("John", "Smith","johnsmith@gmail.com");

        Booking bookings1= new Booking(room101,guest1,java.time.LocalDate.of(2025, 7, 10), java.time.LocalDate.of(2025, 7, 17));
        Booking bookings2=new Booking(room102,guest2,java.time.LocalDate.of(2025, 8, 10), java.time.LocalDate.of(2025, 8, 17));

        List<Booking>bookings=new ArrayList<>();
        bookings.add(bookings1);
        bookings.add(bookings2);

        manager.printBookedUsers(rooms, bookings);
        // 1. Initialize the Hotel system
        Hotel hotel102 = new Hotel("Grand Java Hotel");

        // 2. Populate hotel with rooms
        Room room8000 = new Room("Standard", 100);
        Room room8001 = new Room("Deluxe", 200);
        Room room8002 = new Room("Suite", 300);
        Room room8003= new Room("Standard", 120);
        hotel.addRoom(room8000);
        hotel.addRoom(room8001);
        hotel.addRoom(room8002);
        hotel.addRoom(room8003);

        // Populate hotel with guests
        Guest guest8000 = new Guest("Alice", "Johnson", "alice@example.com");
        Guest guest8001 = new Guest("Bob", "Smith", "bob@example.com");
        Guest guest8002 = new Guest("Charlie", "Brown", "charlie@example.com");
        hotel.registerGuests(guest8000);
        hotel.registerGuests(guest8001);
        hotel.registerGuests(guest8002);

        // Create bookings
        hotel.makeBooking(room8000, guest8000, LocalDate.of(2025, 7, 20), LocalDate.of(2025, 7, 23));
        hotel.makeBooking(room8001, guest8001, LocalDate.of(2025, 7, 21), LocalDate.of(2025, 7, 24));
        hotel.makeBooking(room8002, guest8002, LocalDate.of(2025, 7, 25), LocalDate.of(2025, 7, 27)); // guest1 second booking




        System.out.println("\nRooms with rate above $150:");
        List<Room> expensiveRooms = hotel.getRoomsAboveRate(150.0);
        expensiveRooms.forEach(System.out::println);

        System.out.println("\nAll guest names:");
        List<String> guestNames = hotel.getAllGuestNames();
        guestNames.forEach(System.out::println);

        System.out.println("\nTotal revenue from bookings: $" + hotel.calculateTotalRevenue());


        String mostFrequentRoomType = hotel.getMostFrequentRoomTypeBooked();
        System.out.println("\nMost frequently booked room type: " + mostFrequentRoomType);

        Set<Guest> multiBookingGuests = hotel.getGuestsWithMultipleBookings();
        System.out.println("\nGuests with multiple bookings:");
        multiBookingGuests.forEach(System.out::println);

        long countAliceBookings = hotel.countBookingsForGuest(guest1);
        System.out.println("\nNumber of bookings for Alice Johnson: " + countAliceBookings);

        boolean anyAvailable = hotel.isAnyRoomAvailable();
        System.out.println("\nIs any room available? " + anyAvailable);

        hotel.getMostExpensiveRoom().ifPresent(room8 ->
                System.out.println("\nMost expensive room: " + room)
        );


        /*
        GuestService guestService = new GuestService();

        try {
            Guest newGuest = new Guest("John", "Doe", "john.doe@example.com");
            guestService.saveGuest(newGuest);
            System.out.println("Guest saved.");

            Guest guest1001 = guestService.getGuestById(1);
            System.out.println("Retrieved guest: " + guest1001);

            System.out.println("All guests:");
            for (Guest g : guestService.getAllGuests()) {
                System.out.println(g);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        GuestService guestService1 = new GuestService();

        if (guestService1.testConnection()) {
            System.out.println("Connection is GOOD!");
        } else {
            System.out.println("Connection FAILED!");
        }

    */
       GuestService guestService = new GuestService();

        try {
            if (guestService.testConnection()) {
                System.out.println("Connected to database successfully!");

                Guest guest254 = new Guest("John", "Doe", "john.doe@example.com");

                guestService.saveGuest(guest);
                System.out.println("Guest saved: " + guest);

                Guest fetched = guestService.getGuestById(guest.getGuestId());
                System.out.println("Fetched guest: " + fetched);

                System.out.println("All guests:");
                guestService.getAllGuests().forEach(System.out::println);

                guest.setEmail("john.newemail@example.com");
                guestService.updateGuestById(guest);
                System.out.println("Guest updated.");

                guestService.deleteGuestById(guest.getGuestId());
                System.out.println("Guest deleted.");
            } else {
                System.out.println("Failed to connect to database.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
    }

