package repository;

import domain.Customer;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CustomerRepository {
    private static final Map<String, Customer> customerById = new HashMap<>();


    public static Optional<Customer> findById(String accountNumber){
        return Optional.ofNullable(customerById.get(accountNumber));
    }
}
