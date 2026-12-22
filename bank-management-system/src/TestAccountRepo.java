import Repository.jdbcRepository.JdbcAccountRepo;

import java.util.TimeZone;

import Domain.Account;

public class TestAccountRepo {

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kathmandu"));

        JdbcAccountRepo accountRepo = new JdbcAccountRepo();

        var result = accountRepo.findById(3);

        if (result.isPresent()) {
            Account account = result.get();

            System.out.println("Account ID: " + account.getAccountId());
            System.out.println("Account Number: " + account.getAccountNum());
            System.out.println("Account Type: " + account.getAccountType());
            System.out.println("Customer ID: " + account.getCustomerId());
            System.out.println("Balance: " + account.getBalance());
            System.out.println("Status: " + account.getAccountStatus());
        } else {
            System.out.println("Account not found");
        }
    }
}