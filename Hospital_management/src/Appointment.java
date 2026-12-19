import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Scanner;

public class Appointment {
    private Scanner scanner;
    private Connection connection;
    PreparedStatement statement;
    ResultSet status;

    public Appointment(Scanner scanner, Connection connection) {
        this.scanner = scanner;
        this.connection = connection;

    }

    public void AddAppointment(Patient patient, Doctor doctor) {
        System.out.println("Enter the patient id:");
        int patId = scanner.nextInt();

        System.out.println("Enter the doctor id:");
        int DoctorId = scanner.nextInt();
        scanner.nextLine();
        System.out.println("enter appointment date (YYYY-MM-DD)");
        String date = scanner.nextLine();
        LocalDate dateTime = LocalDate.parse(date);

        if (patient.CheckPatient(patId) && doctor.CheckDoctor(DoctorId)) {
            if (checkDoctorAvailability(DoctorId, dateTime, connection, statement)) {
                try {

                    String AppointBook = "INSERT INTO Appointments(patient_id,doctor_id,appointment_date) VALUES(?,?,?)";
                    statement = connection.prepareStatement(AppointBook);
                    statement.setInt(1, patId);
                    statement.setInt(2, DoctorId);

                    statement.setObject(3, dateTime);
                    int rowsAffected = statement.executeUpdate();
                    if (rowsAffected > 0) {
                        System.out.println("Appointment suscessfully booked!");
                    } else {
                        System.out.println("something went wrong on booking appointment");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }

            } else {
                System.out.println("doctor not available");
            }
        } else {
            System.out.println("either doctorid or patientid not available ");
        }

    }

    private boolean checkDoctorAvailability(int doctorId, LocalDate timestamp, Connection connection2,
            PreparedStatement statement) {
        String query = "SELECT COUNT(*) FROM Appointments WHERE doctor_id=? AND appointment_date=?";
        try {
            statement = connection2.prepareStatement(query);
            statement.setInt(1, doctorId);
            statement.setObject(2, timestamp);
            status = statement.executeQuery();
            if (status.next()) {
                int count = status.getInt(1);
                if (count == 0) {
                    return true;

                } else {
                    return false;
                }

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;

    }

    public void viewAppoint() {
        String readQuery = "SELECT * FROM Appointments";
        try {
            statement = connection.prepareStatement(readQuery);
            status = statement.executeQuery();
            while (status.next()) {
                int id = status.getInt("id");
                int patId = status.getInt("patient_id");
                int docId = status.getInt("doctor_id");

                Object date = status.getObject("appointment_date");
                System.out.println(id + " | " + patId + " | " + docId + " | " + date);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void ViewAppointmentById(int Id) {
        try {
            String viewAppoint = "SELECT * FROM Appointments WHERE id=?";
            statement = connection.prepareStatement(viewAppoint);
            statement.setInt(1, Id);
            boolean result = statement.execute();
            if (result) {
                status = statement.executeQuery();
                while (status.next()) {
                    System.out.println(status.getInt("id") + " | " + status.getInt("patient_id") + " | "
                            + status.getInt("doctor_id") + " | " + status.getString("appointment_date"));
                }

            } else {
                System.out.println("no appointment found by this id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
