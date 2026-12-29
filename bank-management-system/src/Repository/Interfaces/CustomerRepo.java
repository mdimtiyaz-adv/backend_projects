package Repository.Interfaces;

import java.util.List;
import java.util.Optional;

import Domain.Customer;

public interface CustomerRepo {

    public void save(Customer customer);

    public Optional<Customer> findByCustomerId(int customerId);

    public Optional<Customer> findByEmail(String email);

    public List<Customer> findAll();

    public void updateStatus(int customerID, String status);
}
