package main.java.com.bookmystay.util;

import java.util.HashMap;
import java.util.Map;

public class RoomIdGenerator {

    private static final Map<String, Integer> roomCounters = new HashMap<>();

    static {
        roomCounters.put("Single", 101);
        roomCounters.put("Double", 201);
        roomCounters.put("Suite", 301);
    }

    public static String generateRoomId(String roomType) {

        int currentNumber = roomCounters.getOrDefault(roomType, 100);

        String roomId;

        switch (roomType) {

            case "Single":
                roomId = "S" + currentNumber;
                break;

            case "Double":
                roomId = "D" + currentNumber;
                break;

            case "Suite":
                roomId = "SU" + currentNumber;
                break;

            default:
                roomId = "R" + currentNumber;
        }

        roomCounters.put(roomType, currentNumber + 1);

        return roomId;
    }

}