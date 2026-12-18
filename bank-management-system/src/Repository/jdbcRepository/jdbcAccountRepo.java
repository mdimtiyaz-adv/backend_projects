package Repository.jdbcRepository;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;
import java.util.TimeZone;

import Domain.Account;
import Repository.Interfaces.AccountRepo;

public class jdbcAccountRepo implements AccountRepo {

    @Override
    public void save(Account account) {

        throw new UnsupportedOperationException("Unimplemented method 'save'");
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
    }try(

    Connection connection = Config.DatabaseConnection.getConnection())
    {

    }
}
