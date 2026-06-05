package service;
import java.util.List;
import beans.Booking;
import beans.Room;
import exceptions.BookingNotFoundException;
import exceptions.RoomAlreadyBookedException;
import exceptions.RoomNotFoundException;
public interface HotelService {
    List<Room> getAvailableRooms();
    void bookRoom(int roomNo, String name, String mobile, int days) throws RoomNotFoundException, RoomAlreadyBookedException;
    void cancelBooking(int roomNo) throws BookingNotFoundException, RoomNotFoundException;
    List<Booking> getBookings();
    Booking getBookingByRoomNo(int roomNo) throws BookingNotFoundException;
}
