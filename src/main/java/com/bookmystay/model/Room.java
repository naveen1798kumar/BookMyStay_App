package main.java.com.bookmystay.model;

import java.util.List;

public class Room {
    private String roomType;
    private int availableCount;
    private double price;
    private List<String> amenities;

    public Room(String roomType, int availableCount, double price, List<String> amenities) {
        this.roomType = roomType;
        this.availableCount = availableCount;
        this.price = price;
        this.amenities = amenities;
    }

    public String getRoomType() {
        return roomType;
    }
    public int getAvailableCount() {
        return availableCount;
    }
    public double getPrice() {
        return price;
    }
    public List<String> getAmenities() {
        return amenities;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    public void setAvailableCount(int availableCount) {
        this.availableCount = availableCount;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }

    @Override
    public String toString() {
        return "Room Type : " + roomType +
                "\nAvailable Rooms : " + availableCount +
                "\nPrice Per Night : ₹" + price +
                "\nAmenities : " + amenities;
    }
}
