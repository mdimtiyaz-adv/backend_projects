import Repository.jdbcRepository.JdbcAccountRepo;
import Repository.jdbcRepository.jdbcCostumerRepo;
import Repository.jdbcRepository.jdbcTransactionRepo;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.TimeZone;

import Domain.Account;
import Domain.Customer;
import Domain.Transaction;
import Domain.TransactionFilter;

public class TestAccountRepo {

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kathmandu"));

        // JdbcAccountRepo accountRepo = new JdbcAccountRepo();

        // var result = accountRepo.findById(3);
        // var result = accountRepo.findByAccountNumber("12345");
        // var result = accountRepo.findAllByCustomerId(2);
        // accountRepo.updateStatus(3, "BLOCKED");
        // var result = accountRepo.findAll();

        // ListIterator<Account> listIt = result.listIterator();

        // while (listIt.hasNext()) {
        // Account account = listIt.next();

        // System.out.println("Account ID: " + account.getAccountId());
        // System.out.println("Account Number: " + account.getAccountNum());
        // System.out.println("Account Type: " + account.getAccountType());
        // System.out.println("Customer ID: " + account.getCustomerId());
        // System.out.println("Balance: " + account.getBalance());
        // System.out.println("Status: " + account.getAccountStatus());
        // } else {
        // System.out.println("Account not found");
        // }

        // for customer
        // jdbcCostumerRepo customerRepo = new jdbcCostumerRepo();

        // var result = customerRepo.findByCustomerId(2);
        // var result = customerRepo.findByEmail("engimtiyaz@gmail.com");
        // var result = customerRepo.findAll();
        // customerRepo.updateStatus(3, "BLOCKED");
        // var result = accountRepo.findAll();

        // ListIterator<Customer> listIt = result.listIterator();

        // while (listIt.hasNext()) {
        // Customer customer = listIt.next();

        // System.out.println("Customer ID : " + customer.getCustomerID());
        // // System.out.println("Account Number: " + account.getAccountNum());
        // System.out.println("customer name: " + customer.getCustomerName());
        // System.out.println("email: " + customer.getEmail());
        // System.out.println("Phone number: " + customer.getPhoneNumber());
        // System.out.println("address: " + customer.getAddress());
        // System.out.println("status: " + customer.getStatus());
        // }
        // for transaction
        jdbcTransactionRepo transactionRepo = new jdbcTransactionRepo();
        TransactionFilter transactionFilter = new TransactionFilter(null, null, null, null, "COMPLETED", null, null,
                null);
        // var result = transactionRepo.findById(5);
        var result = transactionRepo.findByFilter(transactionFilter);
        ListIterator<Transaction> listIt = result.listIterator();
        // if (result.isPresent()) {
        while (listIt.hasNext()) {

            Transaction transaction = listIt.next();

            System.out.println("transaction ID : " + transaction.getTransactionId());
            System.out.println("account Id:" + transaction.getAccountId());
            System.out.println("amount:" + transaction.getAmount());
            System.out.println("transaction Type:" + transaction.getTransactionType());
            System.out.println("transaction category:" + transaction.getTransactionCategory());

            System.out.println("status: " + transaction.getStatus());
            System.out.println("created at:" + transaction.getCreatedAt());
        }

    }
}