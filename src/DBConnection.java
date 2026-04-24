import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // IMPORTANT
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gym_db",
                "root",
                "SyeDM@@z@li123"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}