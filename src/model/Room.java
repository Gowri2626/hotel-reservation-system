package model;

import java.util.Objects;

public class Room implements IRoom {
    private final String roomNumber;
    private final Double price;
    private final RoomType roomType;
    public Room(String roomNumber, Double price, RoomType roomType) {
        if(roomNumber==null || roomNumber.trim().isEmpty()){
            throw new IllegalArgumentException("Room number cannot be null or empty");
        }
        if(price==null || price<0){
            throw new IllegalArgumentException("Price cannot be non-negative");
        }
        if(roomType==null){
            throw new IllegalArgumentException("Room type cannot be null");
        }
        this.roomNumber = roomNumber;
        this.price = price;
        this.roomType = roomType;
    }

    public String getRoomNumber() {
        return roomNumber;
    }
    public Double getRoomPrice() {
        return price;
    }

    public RoomType getRoomType() {
        return roomType;
    }
    public boolean isFree() {
        return price==0.0;
    }
    @Override
    public String toString() {
        return "RoomNumber: " + roomNumber + ", Price: " + price + ", RoomType: " + roomType;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
       if(!(o instanceof Room)) return false;
       Room r = (Room) o;
       return roomNumber.equals(r.roomNumber);
    }
    @Override
    public int hashCode() {
        return Objects.hash(roomNumber);
    }
}
