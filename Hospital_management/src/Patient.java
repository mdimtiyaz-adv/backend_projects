import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
    private Connection connection;
    private Scanner scanner;
    PreparedStatement statement;
    ResultSet result;

    public Patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;

    }

    public void addPatient() {
        System.out.println("enter the patient name:");
        String name = scanner.nextLine();

        System.out.println("enter the patient age:");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("enter the patient gender:");
        String gender = scanner.nextLine();

        try {
            String query = "INSERT INTO Patients(name,age,gender) VALUES(?,?,?)";
            statement = connection.prepareStatement(query);
            statement.setString(1, name);
            statement.setInt(2, age);
            statement.setString(3, gender);
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("data inserted suscessfully");

            } else {
                System.out.println("something went wrong in insertion");
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }

    }

    public void viewPatients() {
        String readQuery = "SELECT * FROM Patients";
        try {
            statement = connection.prepareStatement(readQuery);

            result = statement.executeQuery();
            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("name");
                int age = result.getInt("age");
                String gender = result.getString("gender");
                System.out.println(id + " | " + name + " | " + age + " | " + gender);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public boolean CheckPatient(int id) {
        String checkById = "SELECT * FROM Patients WHERE id=?";
        try {
            statement = connection.prepareStatement(checkById);
            statement.setInt(1, id);
            result = statement.executeQuery();
            if (result.next()) {
                return true;
            }

            else {
                return false;
            }
        } catch (

        SQLException e) {
            e.printStackTrace();
        }
        return false;

    }

    public void getPatientById(int id) {
        String query = "SELECT * FROM Patients WHERE id=?";

        try {
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            result = statement.executeQuery();

            if (result.next()) {
                System.out.println(result.getInt("id") + " | "
                        + result.getString("name") + " | "
                        + result.getInt("age") + " | "
                        + result.getString("gender"));
            } else {
                System.out.println("Patient not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}