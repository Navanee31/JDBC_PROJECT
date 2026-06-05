package connection;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    private static final String BASE_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "hotel_db";
    private static final String jdbc_url = BASE_URL + DB_NAME;
    private static final String username = "root";
    private static final String password = "root";
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(jdbc_url, username, password);
        } catch (Exception e) {
        	e.printStackTrace();
        }
        return con;
    }
    public static Connection getBaseConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(BASE_URL, username, password);
        } catch (Exception e) {
        	e.printStackTrace();
        }
        return con;
    }
}
