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

        System.out.println("\n========== ROOM INVENTORY ==========");

        for (Room room : repository.getRooms().values()) {

            System.out.println(room);
            System.out.println("-----------------------------");

        }

    }

    public boolean isRoomAvailable(String roomType) {

        Room room = repository.getRooms().get(roomType);

        return room != null && room.getAvailableCount() > 0;

    }

    public void reduceRoomCount(String roomType) {

        Room room = repository.getRooms().get(roomType);

        if (room != null && room.getAvailableCount() > 0) {

            room.setAvailableCount(room.getAvailableCount() - 1);

        }

    }

    public void updateRoomCount(String roomType, int count) {

        Room room = repository.getRooms().get(roomType);

        if (room != null) {

            room.setAvailableCount(count);

        }

    }

    public void updateRoomPrice(String roomType, double price) {

        Room room = repository.getRooms().get(roomType);

        if (room != null) {

            room.setPrice(price);

        }

    }

}