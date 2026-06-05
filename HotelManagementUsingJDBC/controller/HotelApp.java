package controller;
import java.util.List;
import java.util.Scanner;
import beans.Booking;
import beans.Room;
import exceptions.InvalidChoiceException;
import service.HotelService;
import service.HotelServiceImpl;
public class HotelApp {
    private static HotelService hotelService = new HotelServiceImpl();
    private static void initializeDatabase() {
        String createDBSQL = "CREATE DATABASE IF NOT EXISTS hotel_db";
        String createRoomsTableSQL = "CREATE TABLE IF NOT EXISTS rooms (" +
                                     "room_no INT PRIMARY KEY, " +
                                     "type VARCHAR(50), " +
                                     "price DOUBLE, " +
                                     "booked BOOLEAN DEFAULT FALSE)";
        
        String createCustomersTableSQL = "CREATE TABLE IF NOT EXISTS customers (" +
                                         "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                         "name VARCHAR(100), " +
                                         "mobile VARCHAR(20))";
        
        String createBookingsTableSQL = "CREATE TABLE IF NOT EXISTS bookings (" +
                                        "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                        "customer_id INT, " +
                                        "room_no INT, " +
                                        "days INT, " +
                                        "booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                                        "FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE, " +
                                        "FOREIGN KEY (room_no) REFERENCES rooms(room_no) ON DELETE CASCADE)";
        String checkRoomsSQL = "SELECT COUNT(*) FROM rooms";
        // Step 1: Create database if it does not exist
        try (java.sql.Connection baseCon = connection.DBConnection.getBaseConnection();
             java.sql.Statement baseSt = baseCon.createStatement()) {
            if (baseCon != null) {
                baseSt.execute(createDBSQL);
            }
        } catch (Exception e) {
            System.err.println("Could not create database: " + e.getMessage());
        }
        // Step 2: Create tables and populate default rooms
        try (java.sql.Connection con = connection.DBConnection.getConnection();
             java.sql.Statement st = con.createStatement()) {
            
            if (con != null) {
                st.execute(createRoomsTableSQL);
                st.execute(createCustomersTableSQL);
                st.execute(createBookingsTableSQL);
                java.sql.ResultSet rs = st.executeQuery(checkRoomsSQL);
                if (rs.next() && rs.getInt(1) == 0) {
                    System.out.println("Initializing database with default rooms...");
                    dao.RoomDao roomDao = new dao.RoomDaoImpl();
                    roomDao.save(new beans.Room(101, "Single", 1000.00));
                    roomDao.save(new beans.Room(102, "Single", 1000.00));
                    roomDao.save(new beans.Room(201, "Double", 2000.00));
                    roomDao.save(new beans.Room(202, "Double", 2000.00));
                    roomDao.save(new beans.Room(301, "Deluxe", 3000.00));
                    roomDao.save(new beans.Room(302, "Deluxe", 3000.00));
                    System.out.println("Default rooms initialized successfully!");
                }
            } else {
                System.out.println("Warning: Could not establish a database connection. Please check if your MySQL server is running.");
            }
        } catch (Exception e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        initializeDatabase();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("=====Hotel Management System=====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            
            String choiceStr = scanner.nextLine();
            try {
                int choice;
                try {
                    choice = Integer.parseInt(choiceStr);
                } catch (NumberFormatException e) {
                    throw new InvalidChoiceException("Invalid input! Please enter a number.");
                }
                switch (choice) {
                    case 1:
                        showAvailableRooms();
                        break;
                    case 2:
                        bookRoom(scanner);
                        break;
                    case 3:
                        cancelBooking(scanner);
                        break;
                    case 4:
                        showBookings();
                        break;
                    case 5:
                        generateBill(scanner);
                        break;
                    case 6:
                        System.out.println("Thank You");
                        scanner.close();
                        System.exit(0);
                    default:
                        throw new InvalidChoiceException("Invalid choice! Please select an option between 1 and 6.");
                }
            } catch (InvalidChoiceException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }
    private static void showAvailableRooms() {
        List<Room> rooms = hotelService.getAvailableRooms();
        if (rooms.isEmpty()) {
            System.out.println("No Available Rooms.");
            return;
        }
        System.out.println("Available Rooms:");
        for (Room r : rooms) {
            System.out.println("Room No: " + r.getRoomNo() + " Type: " + r.getType() + " Price: " + r.getPrice());
        }
    }
    private static void bookRoom(Scanner scanner) {
        try {
            System.out.print("Room No: ");
            int roomNo = Integer.parseInt(scanner.nextLine());
            System.out.print("Name : ");
            String name = scanner.nextLine();
            System.out.print("Mobile: ");
            String mobile = scanner.nextLine();
            System.out.print("Days: ");
            int days = Integer.parseInt(scanner.nextLine());
            
            hotelService.bookRoom(roomNo, name, mobile, days);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Room No and Days must be numbers.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static void cancelBooking(Scanner scanner) {
        try {
            System.out.print("Room No: ");
            int roomNo = Integer.parseInt(scanner.nextLine());
            hotelService.cancelBooking(roomNo);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Room No!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static void showBookings() {
        List<Booking> bookings = hotelService.getBookings();
        if (bookings.isEmpty()) {
            System.out.println("No Bookings Available");
            return;
        }
        System.out.println("Booked Rooms:");
        for (Booking b : bookings) {
            System.out.println("Customer: " + b.getCustomer().getName() + 
                               " Mobile: " + b.getCustomer().getMobile() + 
                               " Room: " + b.getRoom().getRoomNo() + 
                               " Type: " + b.getRoom().getType() + 
                               " Days: " + b.getDays() + 
                               " Bill: " + b.calculateBill());
        }
    }
    private static void generateBill(Scanner scanner) {
        try {
            System.out.print("Room No: ");
            int roomNo = Integer.parseInt(scanner.nextLine());
            Booking b = hotelService.getBookingByRoomNo(roomNo);
            
            System.out.println("-------Bill-------");
            System.out.println("Customer: " + b.getCustomer().getName());
            System.out.println("Room no: " + b.getRoom().getRoomNo());
            System.out.println("Days: " + b.getDays());
            System.out.println("Total bill : " + b.calculateBill());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Room No!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
