package main.java.com.bookmystay.service;

import main.java.com.bookmystay.model.Room;
import main.java.com.bookmystay.repository.HotelRepository;

import java.util.Arrays;

public class InventoryService {

    private HotelRepository repository;

    public InventoryService(HotelRepository repository) {
        this.repository = repository;
    }

    public void initializeInventory() {

        repository.getRooms().put("Single",
                new Room(
                        "Single",
                        10,
                        2000,
                        Arrays.asList("WiFi", "AC", "TV")
                ));

        repository.getRooms().put("Double",
                new Room(
                        "Double",
                        8,
                        3500,
                        Arrays.asList("WiFi", "AC", "TV", "Mini Fridge")
                ));

        repository.getRooms().put("Suite",
                new Room(
                        "Suite",
                        5,
                        6000,
                        Arrays.asList("WiFi", "AC", "TV", "Balcony", "Jacuzzi")
                ));

        System.out.println("Inventory Initialized Successfully.");
    }

    public void displayInventory() {

        System.out.println("\n===== HOTEL INVENTORY =====");

        for (Room room : repository.getRooms().values()) {

            System.out.println("------------------------------");
            System.out.println(room);
        }

    }

    public void updateRoomCount(String roomType, int count) {

        Room room = repository.getRooms().get(roomType);

        if (room != null) {

            room.setAvailableCount(count);

            System.out.println(roomType + " room count updated.");
        } else {

            System.out.println("Room type not found.");
        }

    }

    public void updateRoomPrice(String roomType, double price) {

        Room room = repository.getRooms().get(roomType);

        if (room != null) {

            room.setPrice(price);

            System.out.println(roomType + " price updated.");
        } else {

            System.out.println("Room type not found.");
        }

    }

    public boolean isAvailable(String roomType) {

        Room room = repository.getRooms().get(roomType);

        return room != null && room.getAvailableCount() > 0;
    }

}