package pl.rentit.infrastructure;

import pl.rentit.domain.Customer;
import pl.rentit.domain.CustomerRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CustomerRepositoryInMemory implements CustomerRepository {

    private final HashMap<UUID, Customer> customers = new HashMap<>();

    @Override
    public void save(Customer customer) {
        customer = EntityValidator.requireValid(customer);
        customers.put(customer.getId(), customer);
    }

    @Override
    public Optional<Customer> findById(UUID id) {
        return Optional.ofNullable(customers.get(id));
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    @Override
    public boolean existsByEmail(String email) {
        return customers.values().stream()
                .anyMatch(customer ->
                        customer.getEmail().equalsIgnoreCase(email.trim())
                );
    }

    @Override
    public void deleteById(UUID id) {
        customers.remove(id);
    }
}
