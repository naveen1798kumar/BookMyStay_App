package main.java.com.bookmystay.model;

public class Room {
    private String roomType;
    private int availableCount;
    private double price;

    public Room(String roomType, int availableCount, double price) {
        this.roomType = roomType;
        this.availableCount = availableCount;
        this.price = price;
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

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    public void setAvailableCount(int availableCount) {
        this.availableCount = availableCount;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Room Type : " + roomType +
                "\nAvailable Rooms : " + availableCount +
                "\nPrice Per Night : ₹" + price;
    }
}
