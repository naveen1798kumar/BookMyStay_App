package main.java.com.bookmystay;

import main.java.com.bookmystay.repository.HotelRepository;
import main.java.com.bookmystay.service.InventoryService;
import main.java.com.bookmystay.service.SearchService;

public class Main {

    public static void main(String[] args) {

        HotelRepository repository = new HotelRepository();

        InventoryService inventoryService =
                new InventoryService(repository);

        SearchService searchService =
                new SearchService(repository);

        inventoryService.initializeInventory();

        inventoryService.displayInventory();

        inventoryService.updateRoomPrice("Single",2500);

        inventoryService.updateRoomCount("Suite",3);

        searchService.displayAvailableRooms();

        searchService.searchRoom("Suite");

        searchService.showAmenities("Suite");

        System.out.println();

        System.out.println("Suite Available : "
                + searchService.isRoomAvailable("Suite"));

    }

}