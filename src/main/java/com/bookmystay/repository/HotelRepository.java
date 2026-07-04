package main.java.com.bookmystay.repository;

import java.util.HashMap;
import java.util.Map;

public class HotelRepository {

    private Map<String, Integer> roomInventory = new HashMap<>();
    private Map<String, Double> roomPrices = new HashMap<>();

    public Map<String, Integer> getRoomInventory() {
        return roomInventory;
    }

    public Map<String, Double> getRoomPrices() {
        return roomPrices;
    }
}