import java.sql.Statement;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class connection {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:postgresql://localhost:5433/hospital";
        String username = "postgres";
        String password = "YOUR_EXISTING_PASSWORD";
        return DriverManager.getConnection(url, username, password);
    }

    public static void CloseConnection(Connection connection, Scanner scanner)
            throws SQLException {

        connection.close();

        scanner.close();

    }

}
