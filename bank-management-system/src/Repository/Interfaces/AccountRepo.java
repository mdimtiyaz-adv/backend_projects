package Repository.Interfaces;

import java.util.List;

import java.util.Optional;

import Domain.Account;

public interface AccountRepo {

    public void save(Account account);

    public Optional<Account> findById(int accountId);

    public Optional<Account> findByAccountNumber(String accountNumber);

    public List<Account> findAllByCustomerId(int customerId);

    public List<Account> findAll();

    public void update(Account account);

    public void updateStatus(int accountId, String status);
}
