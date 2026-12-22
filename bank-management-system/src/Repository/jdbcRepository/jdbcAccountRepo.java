package Repository.jdbcRepository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Domain.Account;
import Repository.Interfaces.AccountRepo;
import Exception.DatabaseException;

public class JdbcAccountRepo implements AccountRepo {
    
    private Account mapRow(ResultSet data) throws SQLException {

        int accountId = data.getInt("account_id");
        String accountNumber = data.getString("account_num");
        String accountType = data.getString("account_type");
        int customerId = data.getInt("customer_id");
        BigDecimal balance = data.getBigDecimal("balance");
        String accountStatus = data.getString("account_status");
        LocalDateTime createdAt = data.getTimestamp("created_at").toLocalDateTime();

        return new Account(
                accountId,
                accountNumber,
                accountType,
                customerId,
                balance,
                accountStatus,
                createdAt);
    }

    @Override
    public void save(Account account) {
        String sql = "INSERT INTO accounts(account_num,account_type,customer_id,balance,account_status) VALUES(?,?,?,?,?)";

        try (

                Connection connection = Config.DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, account.getAccountNum());
            statement.setString(2, account.getAccountType());
            statement.setInt(3, account.getCustomerId());
            statement.setBigDecimal(4, account.getBalance());
            statement.setString(5, account.getAccountStatus());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected != 1) {
                throw new DatabaseException("error saving! something doesnt match");
            }

        } catch (SQLException e) {
            throw new DatabaseException("Failed to save account", e);
        }
    }

    @Override
    public Optional<Account> findById(int accountId) {
        String sql = "SELECT * FROM accounts WHERE account_id=? ";

        try (

                Connection connection = Config.DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql))

        {
            statement.setInt(1, accountId);
            try (ResultSet data = statement.executeQuery()) {

                if (data.next()) {
                    return Optional.of(mapRow(data));
                }

                else {
                    return Optional.empty();
                }

            }

        } catch (

        SQLException e) {
            throw new DatabaseException("Failed to find account by account Id", e);
        }

    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {
        String sql = "SELECT * FROM accounts WHERE account_num=? ";

        try (

                Connection connection = Config.DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql))

        {
            statement.setString(1, accountNumber);
            try (ResultSet data = statement.executeQuery()) {

                if (data.next()) {
                    return Optional.of(mapRow(data));
                }

                else {
                    return Optional.empty();
                }

            }

        } catch (SQLException e) {
            throw new DatabaseException("failed to find account by account number", e);
        }

    }

    @Override
    public List<Account> findAllByCustomerId(int customerId) {

        String sql = "SELECT * FROM accounts WHERE customer_id=? ";

        try (

                Connection connection = Config.DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql))

        {
            statement.setInt(1, customerId);
            try (ResultSet data = statement.executeQuery()) {
                List<Account> accounts = new ArrayList<>();

                while (data.next()) {

                    accounts.add(mapRow(data));

                }
                return accounts;

            }

        } catch (SQLException e) {
            throw new DatabaseException("failed to find account by customer ID", e);
        }

    }

    @Override
    public List<Account> findAll() {
        String sql = "SELECT * FROM accounts";

        try (

                Connection connection = Config.DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet data = statement.executeQuery())

        {

            List<Account> accounts = new ArrayList<>();

            while (data.next()) {

                accounts.add(mapRow(data));

            }
            return accounts;

        }

        catch (SQLException e) {
            throw new DatabaseException("Failed to retrieve all accounts", e);
        }

    }

    @Override
    public void updateStatus(int accountId, String status) {

        String sql = "UPDATE accounts SET account_status=?  WHERE account_id=?";
        try (Connection connection = Config.DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status);
            statement.setInt(2, accountId);
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected == 0) {
                throw new DatabaseException("Account not found or could not be updated:" + accountId);

            }

        } catch (SQLException e) {
            throw new DatabaseException("cant update the account", e);
        }
    }
}