package Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Time;
import java.util.TimeZone;

public class DatabaseConnection {

    private static final String url = System.getenv("DB_URL");
    private static final String username = System.getenv("DB_USER");
    private static final String password = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(url, username, password);
    }

    public static void CloseConnection(Connection connection) throws SQLException {
        if (connection != null) {
            connection.close();
        } else {
            System.out.println("connection is not closed");
        }

    }

}
