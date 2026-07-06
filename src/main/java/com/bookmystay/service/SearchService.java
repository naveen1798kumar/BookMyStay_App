package main.java.com.bookmystay.service;

import main.java.com.bookmystay.model.Room;
import main.java.com.bookmystay.repository.HotelRepository;

public class SearchService {

    private HotelRepository repository;

    public SearchService(HotelRepository repository) {
        this.repository = repository;
    }

    public void displayAvailableRooms() {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (Room room : repository.getRooms().values()) {

            if (room.getAvailableCount() > 0) {

                System.out.println("------------------------------");
                System.out.println("Room Type : " + room.getRoomType());
                System.out.println("Available : " + room.getAvailableCount());
                System.out.println("Price : ₹" + room.getPrice());
            }

        }

    }

    public void searchRoom(String roomType) {

        Room room = repository.getRooms().get(roomType);

        if (room == null) {

            System.out.println("Room Type Not Found");

            return;
        }

        System.out.println("\n===== ROOM DETAILS =====");

        System.out.println(room);

    }

    public void showAmenities(String roomType) {

        Room room = repository.getRooms().get(roomType);

        if (room == null) {

            System.out.println("Room Type Not Found");

            return;
        }

        System.out.println("\nAmenities of " + roomType);

        for (String amenity : room.getAmenities()) {

            System.out.println("- " + amenity);

        }

    }

    public boolean isRoomAvailable(String roomType) {

        Room room = repository.getRooms().get(roomType);

        return room != null && room.getAvailableCount() > 0;

    }

}