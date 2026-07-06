package main.java.com.bookmystay.service;

import main.java.com.bookmystay.model.Reservation;
import main.java.com.bookmystay.repository.HotelRepository;
import main.java.com.bookmystay.util.RoomIdGenerator;

public class BookingService {

    private HotelRepository repository;
    private InventoryService inventoryService;

    public BookingService(HotelRepository repository,
                          InventoryService inventoryService) {

        this.repository = repository;
        this.inventoryService = inventoryService;

    }

    // UC3
    public void addBookingRequest(Reservation reservation) {

        repository.getBookingQueue().offer(reservation);

        System.out.println("Booking Request Added Successfully.");

    }

    // UC3
    public void viewBookingQueue() {

        System.out.println("\n========== BOOKING QUEUE ==========");

        if (repository.getBookingQueue().isEmpty()) {

            System.out.println("No Booking Requests.");

            return;
        }

        for (Reservation reservation : repository.getBookingQueue()) {

            System.out.println(reservation);

            System.out.println("-----------------------------");

        }

    }

    // UC4
    public void confirmNextBooking() {

        if (repository.getBookingQueue().isEmpty()) {

            System.out.println("No Booking Requests.");

            return;

        }

        Reservation reservation =
                repository.getBookingQueue().poll();

        if (!inventoryService.isRoomAvailable(reservation.getRoomType())) {

            System.out.println("Room Not Available.");

            return;

        }

        String roomId =
                RoomIdGenerator.generateRoomId(reservation.getRoomType());

        reservation.setAllocatedRoomId(roomId);

        reservation.setBookingStatus("Confirmed");

        repository.getBookedRoomIds().add(roomId);

        repository.getAllocatedRooms()
                .get(reservation.getRoomType())
                .add(roomId);

        inventoryService.reduceRoomCount(reservation.getRoomType());

        repository.getBookingHistory().add(reservation);

        System.out.println();

        System.out.println("Booking Confirmed");

        System.out.println(reservation);

    }

    public void showAllocatedRooms() {

        System.out.println("\n========== ALLOCATED ROOMS ==========");

        repository.getAllocatedRooms().forEach((type, rooms) -> {

            System.out.println(type + " -> " + rooms);

        });

    }

    public void showBookedRoomIds() {

        System.out.println("\nBooked Room IDs");

        System.out.println(repository.getBookedRoomIds());

    }

    public void viewBookingHistory() {

        System.out.println("\n========== BOOKING HISTORY ==========");

        if (repository.getBookingHistory().isEmpty()) {
            System.out.println("No Booking History Available.");
            return;
        }

        for (Reservation reservation : repository.getBookingHistory()) {
            System.out.println(reservation);
            System.out.println("-----------------------------");
        }
    }

    public void generateReport() {

        System.out.println("\n========== BOOKING REPORT ==========");

        int confirmed = 0;

        for (Reservation reservation : repository.getBookingHistory()) {
            if ("Confirmed".equalsIgnoreCase(reservation.getBookingStatus())) {
                confirmed++;
            }
        }

        System.out.println("Total Confirmed Bookings : " + confirmed);
        System.out.println("Total Booking History    : " + repository.getBookingHistory().size());

        System.out.println("\nCurrent Room Availability");

        repository.getRooms().forEach((type, room) -> {
            System.out.println(type + " : " + room.getAvailableCount());
        });
    }

}