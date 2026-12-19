import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.TimeZone;

public class Main {
    public static void main(String[] args) {
        Connection connect = null;
        Scanner scanner = new Scanner(System.in);

        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kathmandu"));
        try {
            connect = connection.getConnection();
            System.out.println("database connected");
            Patient patient = new Patient(connect, scanner);
            Doctor doctor = new Doctor(connect);
            Appointment appointment = new Appointment(scanner, connect);
            String[] arr = new String[8];
            arr[0] = "Add patient";
            arr[1] = "View patient";
            arr[2] = "get patient by id";
            arr[3] = "view doctor";
            arr[4] = "Book appointment";
            arr[5] = "view all appointment";
            arr[6] = "view appointment by id";
            arr[7] = "Exit";
            System.out.println("welcome to the hospital managemet syatem");
            while (true) {
                System.out.println("HOSPITAL MANAGEMENT SYSTEM");
                for (int i = 1; i <= arr.length; i++) {
                    System.out.println(i + ")" + arr[i - 1]);
                }
                System.out.println("Enter your choice:");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        patient.addPatient();
                        System.out.println();
                        break;
                    case 2:
                        patient.viewPatients();
                        System.out.println();
                        break;

                    case 3:
                        System.out.println("Enter the patient id");
                        int patientId = scanner.nextInt();
                        patient.getPatientById(patientId);
                        System.out.println();
                        break;
                    case 4:
                        doctor.viewDoctor();
                        System.out.println();
                        break;

                    case 5:
                        appointment.AddAppointment(patient, doctor);
                        System.out.println();
                        break;

                    case 6:
                        appointment.viewAppoint();
                        System.out.println();
                        break;

                    case 7:
                        System.out.println("enter the appointment Id:");
                        int appointId = scanner.nextInt();
                        scanner.nextLine();
                        appointment.ViewAppointmentById(appointId);
                        System.out.println();
                        break;
                    case 8:
                        return;
                    default:
                        System.out.println("enter the valid choice");

                }

            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                connection.CloseConnection(connect, scanner);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
}