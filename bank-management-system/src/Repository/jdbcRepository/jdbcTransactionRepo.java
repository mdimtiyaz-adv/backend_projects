package Repository.jdbcRepository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Config.DatabaseConnection;
import Domain.Transaction;
import Domain.TransactionFilter;
import Exception.DatabaseException;
import Repository.Interfaces.TransactionRepo;

public class jdbcTransactionRepo implements TransactionRepo {
    private Transaction mapRow(ResultSet data) throws SQLException {
        int transactionId = data.getInt("transaction_id");
        int accountId = data.getInt("account_id");
        BigDecimal amount = data.getBigDecimal("amount");
        String transactiontype = data.getString("transaction_type");
        String transactionCategory = data.getString("transaction_category");
        String status = data.getString("status");
        LocalDateTime createdAt = data.getTimestamp("created_at").toLocalDateTime();
        Integer tranferId = (Integer) data.getObject("transfer_id");
        Transaction transaction = new Transaction(transactionId, accountId, amount, transactiontype,
                transactionCategory, status, createdAt, tranferId);
        return transaction;

    }

    @Override
    public void save(Transaction transaction) {
        String sql = "INSERT INTO transactions(account_id,amount,transaction_type,transaction_category,status,created_at,transfer_id)VALUES(?,?,?,?,?,?,?)";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, transaction.getAccountId());
            statement.setBigDecimal(2, transaction.getAmount());
            statement.setString(3, transaction.getTransactionType());
            statement.setString(4, transaction.getTransactionCategory());
            statement.setString(5, transaction.getStatus());
            statement.setObject(6, transaction.getCreatedAt());
            statement.setObject(7, transaction.getTransferId());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected != 1) {
                throw new DatabaseException("cannot save the details");
            }

        } catch (SQLException e) {
            throw new DatabaseException("failed to save transaction", e);
        }
    }

    @Override
    public List<Transaction> findAll() {
        String sql = "SELECT * FROM transactions";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet data = statement.executeQuery()) {
            List<Transaction> transactionsList = new ArrayList<Transaction>();
            while (data.next()) {

                transactionsList.add(mapRow(data));
            }
            return transactionsList;

        } catch (SQLException e) {
            throw new DatabaseException("Failed to retrieve data", e);
        }

    }

    @Override
    public Optional<Transaction> findById(int transactionId) {
        String sql = "SELECT * FROM transactions WHERE transaction_id=?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, transactionId);
            try (ResultSet data = statement.executeQuery()) {
                if (data.next()) {

                    return Optional.of(mapRow(data));
                } else {
                    return Optional.empty();
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("transaction id not found", e);

        }
    }

    @Override
    public List<Transaction> findByFilter(TransactionFilter transactionFilter) {
        StringBuilder sql = new StringBuilder("SELECT * FROM transactions WHERE 1=1");
        if (transactionFilter == null) {
            return findAll();
        }
        List<Object> params = new ArrayList<>();
        if (transactionFilter.getAccountId() != null) {
            sql.append(" AND account_id=?");
            params.add(transactionFilter.getAccountId());

        }
        if (transactionFilter.getCatogery() != null) {
            sql.append(" AND transaction_category=?");
            params.add(transactionFilter.getCatogery());

        }
        if (transactionFilter.getStatus() != null) {
            sql.append(" AND status=?");
            params.add(transactionFilter.getStatus());

        }
        if (transactionFilter.getMinAmount() != null) {
            sql.append(" AND amount>=?");
            params.add(transactionFilter.getMinAmount());

        }
        if (transactionFilter.getMaxAmount() != null) {
            sql.append(" AND amount<=?");
            params.add(transactionFilter.getMaxAmount());

        }
        if (transactionFilter.getStartDate() != null) {
            sql.append(" AND created_at>=?");
            params.add(transactionFilter.getStartDate());

        }
        if (transactionFilter.getEndDate() != null) {
            sql.append(" AND created_at<?");
            params.add(transactionFilter.getEndDate());

        }
        if (transactionFilter.getType() != null) {
            sql.append(" AND transaction_type=?");
            params.add(transactionFilter.getType());

        }
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                statement.setObject(i + 1, params.get(i));
            }

            try (ResultSet data = statement.executeQuery()) {
                List<Transaction> transactions = new ArrayList<>();

                while (data.next()) {
                    transactions.add(mapRow(data));

                }
                if (transactions.isEmpty() == true) {
                    throw new DatabaseException("cannot find details");

                } else {
                    return transactions;

                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to filter transactions", e);
        }

    }

}
