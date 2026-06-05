package service;
import java.util.List;
import beans.Booking;
import beans.Customer;
import beans.Room;
import dao.BookingDao;
import dao.BookingDaoImpl;
import dao.CustomerDao;
import dao.CustomerDaoImpl;
import dao.RoomDao;
import dao.RoomDaoImpl;
import exceptions.BookingNotFoundException;
import exceptions.RoomAlreadyBookedException;
import exceptions.RoomNotFoundException;
public class HotelServiceImpl implements HotelService {
    private RoomDao roomDao = new RoomDaoImpl();
    private CustomerDao customerDao = new CustomerDaoImpl();
    private BookingDao bookingDao = new BookingDaoImpl();
    @Override
    public List<Room> getAvailableRooms() {
        return roomDao.findAvailableRooms();
    }
    @Override
    public void bookRoom(int roomNo, String name, String mobile, int days) 
            throws RoomNotFoundException, RoomAlreadyBookedException {
        Room room = roomDao.findByRoomNo(roomNo);
        if (room.isBooked()) {
            throw new RoomAlreadyBookedException("Room " + roomNo + " is already booked.");
        }
        Customer customer = customerDao.findByMobile(mobile);
        int customerId;
        if (customer == null) {
            customer = new Customer(name, mobile);
            customerId = customerDao.save(customer);
            customer.setId(customerId);
        } else {
            customerId = customer.getId();
        }
        Booking booking = new Booking(customer, room, days);
        bookingDao.save(booking, customerId);
        roomDao.updateBookingStatus(roomNo, true);
        System.out.println("Room Booked Successfully");
    }
    @Override
    public void cancelBooking(int roomNo) throws BookingNotFoundException, RoomNotFoundException {
        bookingDao.deleteByRoomNo(roomNo);
        roomDao.updateBookingStatus(roomNo, false);
        System.out.println("Booking Cancelled");
    }
    @Override
    public List<Booking> getBookings() {
        return bookingDao.findAll();
    }
    @Override
    public Booking getBookingByRoomNo(int roomNo) throws BookingNotFoundException {
        return bookingDao.findByRoomNo(roomNo);
    }
}
