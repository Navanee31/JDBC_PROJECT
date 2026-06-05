package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import beans.Room;
import connection.DBConnection;
import exceptions.RoomNotFoundException;
public class RoomDaoImpl implements RoomDao {
    @Override
    public void save(Room room) {
        String sql = "INSERT INTO rooms(room_no, type, price, booked) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, room.getRoomNo());
            ps.setString(2, room.getType());
            ps.setDouble(3, room.getPrice());
            ps.setBoolean(4, room.isBooked());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @Override
    public List<Room> findAll() {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT * FROM rooms";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Room(
                    rs.getInt("room_no"),
                    rs.getString("type"),
                    rs.getDouble("price"),
                    rs.getBoolean("booked")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    @Override
    public List<Room> findAvailableRooms() {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE booked = false";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Room(
                    rs.getInt("room_no"),
                    rs.getString("type"),
                    rs.getDouble("price"),
                    rs.getBoolean("booked")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    @Override
    public Room findByRoomNo(int roomNo) throws RoomNotFoundException {
        String sql = "SELECT * FROM rooms WHERE room_no = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, roomNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Room(
                    rs.getInt("room_no"),
                    rs.getString("type"),
                    rs.getDouble("price"),
                    rs.getBoolean("booked")
                );
            } else {
                throw new RoomNotFoundException("Room " + roomNo + " does not exist.");
            }
        } catch (SQLException e) {
            throw new RoomNotFoundException("Database error: " + e.getMessage());
        }
    }
    @Override
    public void updateBookingStatus(int roomNo, boolean booked) throws RoomNotFoundException {
        String sql = "UPDATE rooms SET booked = ? WHERE room_no = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBoolean(1, booked);
            ps.setInt(2, roomNo);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new RoomNotFoundException("Room " + roomNo + " not found for booking status update.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
