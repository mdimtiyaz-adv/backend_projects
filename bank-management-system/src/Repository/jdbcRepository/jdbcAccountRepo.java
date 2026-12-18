package Repository.jdbcRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.TimeZone;

import Domain.Account;
import Repository.Interfaces.AccountRepo;
import Exception.*;

public class jdbcAccountRepo implements AccountRepo {

    @Override
    public void save(Account account) {
        String Sql = "INSERT INTO accounts(account_num,account_type,customer_id,balance,account_status) VALUES(?,?,?,?,?)";

        try (

                Connection connection = Config.DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(Sql)) {

            statement.setString(1, account.getAccountNum());
            statement.setString(2, account.getAccountType());
            statement.setInt(3, account.getCustomerId());
            statement.setBigDecimal(4, account.getBalance());
            statement.setString(5, account.getAccountStatus());
            int QueryCount = statement.executeUpdate();
            if (QueryCount == 1) {
                System.out.println("inserted suscessfully");
            } else {
                System.out.println("something went wrong while inserting");
            }

        } catch (SQLException e) {
            throw new DatabaseException("Failed to save account");
        }
    }

    @Override
    public Optional<Account> findById(int accountId) {

        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {

        throw new UnsupportedOperationException("Unimplemented method 'findByAccountNumber'");
    }

    @Override
    public List<Account> findAllByCustomerId(int customerId) {

        throw new UnsupportedOperationException("Unimplemented method 'findAllByCustomerId'");
    }

    @Override
    public List<Account> findAll() {

        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public void update(Account account) {

        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void updateStatus(int accountId, String status) {

        throw new UnsupportedOperationException("Unimplemented method 'updateStatus'");
    }
}