import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor {
    private Connection connection;
    PreparedStatement statement;
    ResultSet result;

    public Doctor(Connection connection) {
        this.connection = connection;

    }

    public void viewDoctor() {
        String readQuery = "SELECT * FROM Doctors";
        try {
            statement = connection.prepareStatement(readQuery);
            result = statement.executeQuery();
            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("name");
                int age = result.getInt("age");
                String specialization = result.getString("specialization");
                System.out.println(id + " | " + name + " | " + age + " | " + specialization);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public boolean CheckDoctor(int Id) {
        String checkById = "SELECT * FROM Doctors WHERE id=ID";
        try {

            statement = connection.prepareStatement(checkById);
            result = statement.executeQuery();
            if (result.next()) {
                return true;

            } else {
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;

    }
}
