package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import beans.Booking;
import beans.Customer;
import beans.Room;
import connection.DBConnection;
import exceptions.BookingNotFoundException;
public class BookingDaoImpl implements BookingDao {
    @Override
    public void save(Booking booking, int customerId) {
        String sql = "INSERT INTO bookings(customer_id, room_no, days) VALUES (?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ps.setInt(2, booking.getRoom().getRoomNo());
            ps.setInt(3, booking.getDays());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @Override
    public List<Booking> findAll() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT b.id as booking_id, b.days, " +
                     "c.id as customer_id, c.name, c.mobile, " +
                     "r.room_no, r.type, r.price, r.booked " +
                     "FROM bookings b " +
                     "JOIN customers c ON b.customer_id = c.id " +
                     "JOIN rooms r ON b.room_no = r.room_no";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("mobile")
                );
                Room room = new Room(
                    rs.getInt("room_no"),
                    rs.getString("type"),
                    rs.getDouble("price"),
                    rs.getBoolean("booked")
                );
                list.add(new Booking(
                    rs.getInt("booking_id"),
                    customer,
                    room,
                    rs.getInt("days")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    @Override
    public Booking findByRoomNo(int roomNo) throws BookingNotFoundException {
        String sql = "SELECT b.id as booking_id, b.days, " +
                     "c.id as customer_id, c.name, c.mobile, " +
                     "r.room_no, r.type, r.price, r.booked " +
                     "FROM bookings b " +
                     "JOIN customers c ON b.customer_id = c.id " +
                     "JOIN rooms r ON b.room_no = r.room_no " +
                     "WHERE b.room_no = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, roomNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("mobile")
                );
                Room room = new Room(
                    rs.getInt("room_no"),
                    rs.getString("type"),
                    rs.getDouble("price"),
                    rs.getBoolean("booked")
                );
                return new Booking(
                    rs.getInt("booking_id"),
                    customer,
                    room,
                    rs.getInt("days")
                );
            } else {
                throw new BookingNotFoundException("Booking for room " + roomNo + " not found.");
            }
        } catch (SQLException e) {
            throw new BookingNotFoundException("Database error: " + e.getMessage());
        }
    }
    @Override
    public void deleteByRoomNo(int roomNo) throws BookingNotFoundException {
        String sql = "DELETE FROM bookings WHERE room_no = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, roomNo);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new BookingNotFoundException("Booking for room " + roomNo + " not found to cancel.");
            }
        } catch (SQLException e) {
            throw new BookingNotFoundException("Database error: " + e.getMessage());
        }
    }
}