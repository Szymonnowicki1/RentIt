
package pl.rentit.infrastructure;
import pl.rentit.domain.Customer;
import pl.rentit.domain.CustomerRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class CustomerRepositoryInMemory implements CustomerRepository {

    private final Map<UUID, Customer> customers = new HashMap<>();

    @Override
    public void save(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException(
                    "Klient nie może być pusty."
            );
        }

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
        if (email == null || email.isBlank()) {
            return false;
        }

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
