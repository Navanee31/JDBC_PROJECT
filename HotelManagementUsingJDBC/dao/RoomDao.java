package dao;
import java.util.List;

import beans.Room;
import exceptions.RoomNotFoundException;
public interface RoomDao {
    void save(Room room);
    List<Room> findAll();
    List<Room> findAvailableRooms();
    Room findByRoomNo(int roomNo) throws RoomNotFoundException;
    void updateBookingStatus(int roomNo, boolean booked) throws RoomNotFoundException;
}