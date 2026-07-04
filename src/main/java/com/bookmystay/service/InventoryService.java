package main.java.com.bookmystay.service;

import main.java.com.bookmystay.repository.HotelRepository;

import java.util.Map;

public class InventoryService {

    private HotelRepository repository;

    public InventoryService(HotelRepository repository) {
        this.repository = repository;
    }

    // Initialize Inventory
    public void initializeInventory() {

        repository.getRoomInventory().put("Single", 10);
        repository.getRoomInventory().put("Double", 8);
        repository.getRoomInventory().put("Suite", 5);

        repository.getRoomPrices().put("Single", 2000.0);
        repository.getRoomPrices().put("Double", 3500.0);
        repository.getRoomPrices().put("Suite", 6000.0);

        System.out.println("Inventory Initialized Successfully.\n");
    }

    // Display Inventory
    public void displayInventory() {

        System.out.println("===== HOTEL ROOM INVENTORY =====");

        for (String roomType : repository.getRoomInventory().keySet()) {

            int count = repository.getRoomInventory().get(roomType);
            double price = repository.getRoomPrices().get(roomType);

            System.out.println("----------------------------");
            System.out.println("Room Type : " + roomType);
            System.out.println("Available : " + count);
            System.out.println("Price     : ₹" + price);
        }

        System.out.println("----------------------------");
    }

    // Update Room Count
    public void updateRoomCount(String roomType, int count) {

        if (repository.getRoomInventory().containsKey(roomType)) {

            repository.getRoomInventory().put(roomType, count);

            System.out.println(roomType + " Room Count Updated.");
        } else {
            System.out.println("Room Type Not Found.");
        }

    }

    // Update Price
    public void updateRoomPrice(String roomType, double price) {

        if (repository.getRoomPrices().containsKey(roomType)) {

            repository.getRoomPrices().put(roomType, price);

            System.out.println(roomType + " Price Updated.");
        } else {
            System.out.println("Room Type Not Found.");
        }

    }

    // Check Availability
    public boolean isAvailable(String roomType) {

        Integer rooms = repository.getRoomInventory().get(roomType);

        return rooms != null && rooms > 0;
    }

}