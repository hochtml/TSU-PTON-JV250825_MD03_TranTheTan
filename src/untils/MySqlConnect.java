package untils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySqlConnect {
    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_degree__management" +
                    "user=root&password=1234567");
            return conn;

        } catch (SQLException ex) {
            System.out.println("Lỗi " + ex);
        }
        return null;
    }
}
