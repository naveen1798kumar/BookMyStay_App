package main.java.com.bookmystay;

import main.java.com.bookmystay.model.Reservation;
import main.java.com.bookmystay.model.Service;
import main.java.com.bookmystay.repository.HotelRepository;
import main.java.com.bookmystay.service.AddOnService;
import main.java.com.bookmystay.service.BookingService;
import main.java.com.bookmystay.service.InventoryService;
import main.java.com.bookmystay.service.SearchService;

public class Main {

    public static void main(String[] args) {

        HotelRepository repository = new HotelRepository();

        InventoryService inventoryService =
                new InventoryService(repository);

        SearchService searchService =
                new SearchService(repository);

        BookingService bookingService =
                new BookingService(repository, inventoryService);

        AddOnService addOnService =
                new AddOnService(repository);

        // UC1
        inventoryService.initializeInventory();

        inventoryService.displayInventory();

        // UC2
        searchService.displayAvailableRooms();

        searchService.searchRoom("Suite");

        searchService.showAmenities("Suite");

        // UC3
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

        // UC4
        bookingService.confirmNextBooking();

        bookingService.confirmNextBooking();

        bookingService.confirmNextBooking();

        inventoryService.displayInventory();

        bookingService.showAllocatedRooms();

        bookingService.showBookedRoomIds();

        // UC5

        addOnService.addService("R001",
                new Service("Breakfast", 500));

        addOnService.addService("R001",
                new Service("Spa", 2500));

        addOnService.addService("R001",
                new Service("Airport Pickup", 1200));

        addOnService.addService("R002",
                new Service("Breakfast", 500));

        addOnService.addService("R003",
                new Service("Laundry", 350));

        addOnService.displayServices("R001");

        addOnService.displayServices("R002");

        addOnService.displayServices("R003");

        // UC6 - Booking History & Reporting

        bookingService.viewBookingHistory();

        bookingService.generateReport();
    }

}