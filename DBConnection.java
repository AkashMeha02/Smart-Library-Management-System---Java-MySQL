import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/library_db",
                        "root",
                        "root"
                );
            }
        } catch (Exception e) {
            System.out.println("DB Connection Error: " + e.getMessage());
        }
        return conn;
    }
}