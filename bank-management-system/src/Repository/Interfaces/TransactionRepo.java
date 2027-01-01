package Repository.Interfaces;

import java.util.List;
import java.util.Optional;

import Domain.Transaction;
import Domain.TransactionFilter;

public interface TransactionRepo {
    void save(Transaction transaction);

    List<Transaction> findAll();

    Optional<Transaction> findById(int transactionId);

    List<Transaction> findByFilter(TransactionFilter transactionFilter);
}
