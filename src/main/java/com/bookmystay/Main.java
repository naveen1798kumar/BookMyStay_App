package main.java.com.bookmystay;

import main.java.com.bookmystay.repository.HotelRepository;
import main.java.com.bookmystay.service.InventoryService;

public class Main {

    public static void main(String[] args) {

        HotelRepository repository = new HotelRepository();

        InventoryService inventoryService = new InventoryService(repository);

        inventoryService.initializeInventory();

        inventoryService.displayInventory();

        inventoryService.updateRoomCount("Suite", 3);

        inventoryService.updateRoomPrice("Single", 2500);

        System.out.println();

        inventoryService.displayInventory();

        System.out.println();

        System.out.println("Single Available : "
                + inventoryService.isAvailable("Single"));

        System.out.println("Suite Available : "
                + inventoryService.isAvailable("Suite"));

    }

}