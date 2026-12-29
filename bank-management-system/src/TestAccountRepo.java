import Repository.jdbcRepository.JdbcAccountRepo;
import Repository.jdbcRepository.jdbcCostumerRepo;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.TimeZone;

import Domain.Account;
import Domain.Customer;

public class TestAccountRepo {

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kathmandu"));

        // JdbcAccountRepo accountRepo = new JdbcAccountRepo();

        // // var result = accountRepo.findById(3);
        // // var result = accountRepo.findByAccountNumber("12345");
        // // var result = accountRepo.findAllByCustomerId(2);
        // accountRepo.updateStatus(3, "BLOCKED");
        // var result = accountRepo.findAll();

        // ListIterator<Account> listIt = result.listIterator();

        // while (listIt.hasNext()) {
        // Account account = listIt.next();

        // System.out.println("Account ID: " + account.getAccountId());
        // // System.out.println("Account Number: " + account.getAccountNum());
        // System.out.println("Account Type: " + account.getAccountType());
        // System.out.println("Customer ID: " + account.getCustomerId());
        // System.out.println("Balance: " + account.getBalance());
        // System.out.println("Status: " + account.getAccountStatus());
        // } else {
        // System.out.println("Account not found");
        // }

        // for customer
        jdbcCostumerRepo customerRepo = new jdbcCostumerRepo();

        // var result = customerRepo.findByCustomerId(2);
        // var result = customerRepo.findByEmail("engimtiyaz@gmail.com");
        var result = customerRepo.findAll();
        // customerRepo.updateStatus(3, "BLOCKED");
        // var result = accountRepo.findAll();

        ListIterator<Customer> listIt = result.listIterator();

        while (listIt.hasNext()) {
            Customer customer = listIt.next();

            System.out.println("Customer ID : " + customer.getCustomerID());
            // System.out.println("Account Number: " + account.getAccountNum());
            System.out.println("customer name: " + customer.getCustomerName());
            System.out.println("email: " + customer.getEmail());
            System.out.println("Phone number: " + customer.getPhoneNumber());
            System.out.println("address: " + customer.getAddress());
            System.out.println("status: " + customer.getStatus());
        }
    }
}