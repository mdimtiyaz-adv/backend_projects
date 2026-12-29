package Repository.jdbcRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Config.DatabaseConnection;
import Domain.Customer;
import Exception.DatabaseException;
import Repository.Interfaces.CustomerRepo;

public class jdbcCostumerRepo implements CustomerRepo {

    private Customer mapRow(ResultSet data) throws SQLException {
        int customerId = data.getInt("customer_id");
        String customerName = data.getString("customer_name");
        String email = data.getString("email");
        String phoneNo = data.getString("phone_no");
        String address = data.getString("address");
        String status = data.getString("status");
        Customer customer = new Customer(customerId, customerName, email, phoneNo, address, status);
        return customer;

    }

    @Override
    public void save(Customer customer) {
        String sql = "INSERT INTO customers(customer_name,email,phone_no,address,status) VALUES(?,?,?,?,?)";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);) {

            statement.setString(1, customer.getCustomerName());
            statement.setString(2, customer.getEmail());
            statement.setString(3, customer.getPhoneNumber());
            statement.setString(4, customer.getAddress());
            statement.setString(5, customer.getStatus());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected != 1) {
                throw new DatabaseException("error saving! the customer details");
            }

        } catch (SQLException e) {
            throw new DatabaseException("cannot able to save", e);
        }

    }

    @Override
    public Optional<Customer> findByCustomerId(int customerID) {
        String sql = "SELECT * FROM customers WHERE customer_id=?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerID);
            try (ResultSet data = statement.executeQuery()) {
                if (data.next()) {

                    return Optional.of(mapRow(data));

                } else {
                    return Optional.empty();
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("cannot find customer by Id ", e);
        }

    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        String sql = "SELECT * FROM customers WHERE email=?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet data = statement.executeQuery()) {
                if (data.next()) {

                    return Optional.of(mapRow(data));

                } else {
                    return Optional.empty();
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("cannot find customer by email ", e);

        }
    }

    @Override
    public List<Customer> findAll() {
        String sql = "SELECT * FROM customers";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet data = statement.executeQuery()) {
            List<Customer> customerList = new ArrayList<Customer>();
            while (data.next()) {

                customerList.add(mapRow(data));
            }
            return customerList;

        } catch (SQLException e) {
            throw new DatabaseException("cannot connect aur retrieve data", e);
        }

    }

    @Override
    public void updateStatus(int customerID, String status) {
        String sql = "UPDATE customers SET status=? WHERE customer_id=?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);) {
            statement.setString(1, status);
            statement.setInt(2, customerID);
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected != 1) {
                throw new DatabaseException("mistmatch of customer id or something " + customerID);

            }

        } catch (SQLException e) {
            throw new DatabaseException("can' t able to update or connect", e);
        }

    }

}
