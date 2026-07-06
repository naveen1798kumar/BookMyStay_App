package main.java.com.bookmystay.repository;

import main.java.com.bookmystay.model.Reservation;
import main.java.com.bookmystay.model.Room;
import main.java.com.bookmystay.model.Service;

import java.util.*;

public class HotelRepository {

    // UC1 & UC2
    private Map<String, Room> rooms = new HashMap<>();

    // UC3
    private Queue<Reservation> bookingQueue = new LinkedList<>();

    // UC4
    private Set<String> bookedRoomIds = new HashSet<>();

    // UC4
    private Map<String, Set<String>> allocatedRooms = new HashMap<>();

    // UC5
    private Map<String, List<Service>> reservationServices = new HashMap<>();

    // UC6 (Booking History)
    private List<Reservation> bookingHistory = new ArrayList<>();

    public HotelRepository() {

        allocatedRooms.put("Single", new HashSet<>());
        allocatedRooms.put("Double", new HashSet<>());
        allocatedRooms.put("Suite", new HashSet<>());

    }

    public Map<String, Room> getRooms() {
        return rooms;
    }

    public Queue<Reservation> getBookingQueue() {
        return bookingQueue;
    }

    public Set<String> getBookedRoomIds() {
        return bookedRoomIds;
    }

    public Map<String, Set<String>> getAllocatedRooms() {
        return allocatedRooms;
    }

    public List<Reservation> getBookingHistory() {
        return bookingHistory;
    }

    public Map<String, List<Service>> getReservationServices() {
        return reservationServices;
    }

}