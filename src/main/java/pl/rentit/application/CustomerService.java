package pl.rentit.application;

import pl.rentit.domain.Customer;
import pl.rentit.domain.CustomerRepository;

import java.util.List;
import java.util.UUID;

public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        if (customerRepository == null) {
            throw new IllegalArgumentException(
                    "Repozytorium klientów jest wymagane."
            );
        }

        this.customerRepository = customerRepository;
    }

    public Customer registerCustomer(
            String firstName,
            String lastName,
            String email) {

        if (customerRepository.existsByEmail(email)) {
            throw new IllegalStateException(
                    "Klient z podanym adresem e-mail już istnieje."
            );
        }

        Customer customer = new Customer(
                firstName,
                lastName,
                email
        );

        customerRepository.save(customer);

        return customer;
    }

    public Customer findCustomer(UUID id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Nie znaleziono klienta."
                ));
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
