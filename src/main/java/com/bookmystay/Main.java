package main.java.com.bookmystay;

import main.java.com.bookmystay.model.Reservation;
import main.java.com.bookmystay.repository.HotelRepository;
import main.java.com.bookmystay.service.BookingService;
import main.java.com.bookmystay.service.InventoryService;
import main.java.com.bookmystay.service.SearchService;

public class Main {

    public static void main(String[] args) {

        // Repository
        HotelRepository repository = new HotelRepository();

        // Services
        InventoryService inventoryService = new InventoryService(repository);
        SearchService searchService = new SearchService(repository);
        BookingService bookingService =
                new BookingService(repository, inventoryService);

        // =========================================
        // UC1 - Initialize Room Inventory
        // =========================================

        inventoryService.initializeInventory();

        inventoryService.displayInventory();

        // =========================================
        // UC2 - Search Rooms
        // =========================================

        searchService.displayAvailableRooms();

        searchService.searchRoom("Suite");

        searchService.showAmenities("Suite");

        // =========================================
        // UC3 - Booking Requests (FIFO Queue)
        // =========================================

        Reservation reservation1 =
                new Reservation("R001", "Tony Stark", "Suite", 3);

        Reservation reservation2 =
                new Reservation("R002", "Steve Rogers", "Double", 2);

        Reservation reservation3 =
                new Reservation("R003", "Bruce Banner", "Single", 1);

        bookingService.addBookingRequest(reservation1);
        bookingService.addBookingRequest(reservation2);
        bookingService.addBookingRequest(reservation3);

        bookingService.viewBookingQueue();

        // =========================================
        // UC4 - Confirm Booking & Allocate Room
        // =========================================

        System.out.println("\n========================================");
        System.out.println("CONFIRMING BOOKINGS");
        System.out.println("========================================");

        bookingService.confirmNextBooking();

        bookingService.confirmNextBooking();

        bookingService.confirmNextBooking();

        // =========================================
        // Updated Inventory
        // =========================================

        System.out.println("\n========================================");
        System.out.println("UPDATED INVENTORY");
        System.out.println("========================================");

        inventoryService.displayInventory();

        // =========================================
        // Allocated Rooms
        // =========================================

        bookingService.showAllocatedRooms();

        // =========================================
        // Booked Room IDs
        // =========================================

        bookingService.showBookedRoomIds();

        // =========================================
        // Booking History
        // =========================================

        System.out.println("\n========================================");
        System.out.println("BOOKING HISTORY");
        System.out.println("========================================");

        for (Reservation reservation : repository.getBookingHistory()) {

            System.out.println(reservation);
            System.out.println("--------------------------------------");

        }

    }

}