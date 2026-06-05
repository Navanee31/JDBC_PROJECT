package dao;
import java.util.List;
import beans.Booking;
import exceptions.BookingNotFoundException;
public interface BookingDao {
    void save(Booking booking, int customerId);
    List<Booking> findAll();
    Booking findByRoomNo(int roomNo) throws BookingNotFoundException;
    void deleteByRoomNo(int roomNo) throws BookingNotFoundException;
}