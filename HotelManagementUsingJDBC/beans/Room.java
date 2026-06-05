package beans;
public class Room {
    private int roomNo;
    private String type;
    private double price;
    private boolean booked;
    public Room(int roomNo, String type, double price, boolean booked) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.booked = booked;
    }
    public Room(int roomNo, String type, double price) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.booked = false;
    }
    public int getRoomNo() {
        return roomNo;
    }
    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public boolean isBooked() {
        return booked;
    }
    public void setBooked(boolean booked) {
        this.booked = booked;
    }
    @Override
    public String toString() {
        return "Room [roomNo=" + roomNo + ", type=" + type + ", price=" + price + ", booked=" + booked + "]";
    }
}
