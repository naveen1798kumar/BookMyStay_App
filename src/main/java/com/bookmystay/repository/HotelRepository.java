package main.java.com.bookmystay.repository;

import main.java.com.bookmystay.model.Room;
import java.util.HashMap;
import java.util.Map;

public class HotelRepository {

    private Map<String, Room> rooms = new HashMap<>();

    public Map<String, Room> getRooms() {
        return rooms;
    }
}