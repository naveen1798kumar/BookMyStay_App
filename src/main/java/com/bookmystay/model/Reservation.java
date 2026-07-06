package main.java.com.bookmystay.model;

import java.util.ArrayList;
import java.util.List;

public class Reservation {

    private String reservationId;
    private String guestName;
    private String roomType;
    private int numberOfNights;

    // Will be assigned in UC4
    private String allocatedRoomId;

    // Requested, Confirmed, Cancelled
    private String bookingStatus;

    // Will be used in UC5
    private List<String> addOnServices;

    public Reservation(String reservationId,
                       String guestName,
                       String roomType,
                       int numberOfNights) {

        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.numberOfNights = numberOfNights;

        // Default values
        this.bookingStatus = "Requested";
        this.allocatedRoomId = null;
        this.addOnServices = new ArrayList<>();
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public String getAllocatedRoomId() {
        return allocatedRoomId;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public List<String> getAddOnServices() {
        return addOnServices;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }

    public void setAllocatedRoomId(String allocatedRoomId) {
        this.allocatedRoomId = allocatedRoomId;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public void setAddOnServices(List<String> addOnServices) {
        this.addOnServices = addOnServices;
    }

    @Override
    public String toString() {
        return "Reservation Details\n" +
                "------------------------------\n" +
                "Reservation ID : " + reservationId + "\n" +
                "Guest Name     : " + guestName + "\n" +
                "Room Type      : " + roomType + "\n" +
                "Nights         : " + numberOfNights + "\n" +
                "Status         : " + bookingStatus + "\n" +
                "Allocated Room : " +
                (allocatedRoomId == null ? "Not Allocated" : allocatedRoomId) + "\n" +
                "Add-On Services: " + addOnServices;
    }
}