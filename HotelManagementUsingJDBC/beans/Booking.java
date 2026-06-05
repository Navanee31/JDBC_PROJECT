package beans;
public class Booking implements Bill {
    private int id;
    private Customer customer;
    private Room room;
    private int days;
    public Booking(int id, Customer customer, Room room, int days) {
        this.id = id;
        this.customer = customer;
        this.room = room;
        this.days = days;
    }
    public Booking(Customer customer, Room room, int days) {
        this.customer = customer;
        this.room = room;
        this.days = days;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public Room getRoom() {
        return room;
    }
    public void setRoom(Room room) {
        this.room = room;
    }
    public int getDays() {
        return days;
    }
    public void setDays(int days) {
        this.days = days;
    }
    @Override
    public double calculateBill() {
        return room.getPrice() * days;
    }
    @Override
    public String toString() {
        return "Booking [id=" + id + ", customer=" + customer + ", room=" + room + ", days=" + days + "]";
    }
}
