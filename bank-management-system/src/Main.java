
import java.sql.Connection;
import java.util.TimeZone;

public class Main {
    public static void main(String[] args) {
        Connection connection = null;
        try {
            TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kathmandu"));
            connection = Config.DatabaseConnection.getConnection();
            System.out.println("database connected");

        } catch (Exception e) {
            e.printStackTrace();

        }
        try {
            Config.DatabaseConnection.CloseConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
