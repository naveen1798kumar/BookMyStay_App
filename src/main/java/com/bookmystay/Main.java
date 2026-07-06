package main.java.com.bookmystay;

import main.java.com.bookmystay.model.Reservation;
import main.java.com.bookmystay.repository.HotelRepository;
import main.java.com.bookmystay.service.BookingService;
import main.java.com.bookmystay.service.InventoryService;
import main.java.com.bookmystay.service.SearchService;

public class Main {

    public static void main(String[] args) {

        HotelRepository repository = new HotelRepository();

        InventoryService inventoryService = new InventoryService(repository);

        SearchService searchService = new SearchService(repository);

        BookingService bookingService = new BookingService();

        // Initialize Inventory
        inventoryService.initializeInventory();

        // Display Inventory
        inventoryService.displayInventory();

        // Search Room
        searchService.searchRoom("Suite");

        searchService.showAmenities("Suite");

        // -----------------------------
        // UC3 - Booking Requests
        // -----------------------------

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

        System.out.println("\nQueue Size : "
                + bookingService.getQueueSize());

        bookingService.processNextBooking();

        System.out.println("\nQueue After Processing");

        bookingService.viewBookingQueue();

    }

}