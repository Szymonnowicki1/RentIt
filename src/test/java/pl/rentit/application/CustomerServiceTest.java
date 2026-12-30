package pl.rentit.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.rentit.domain.Customer;
import pl.rentit.infrastructure.CustomerRepositoryInMemory;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private CustomerRepositoryInMemory customerRepository;
    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        customerRepository = new CustomerRepositoryInMemory();
        customerService = new CustomerService(customerRepository);
    }

    @Test
    void shouldRegisterCustomer() {
        Customer customer = customerService.registerCustomer(
                "Jan",
                "Kowalski",
                "jan@example.com"
        );

        assertNotNull(customer);
        assertEquals("jan@example.com", customer.getEmail());
        assertEquals(1, customerRepository.findAll().size());
    }

    @Test
    void shouldNotRegisterCustomerWithDuplicateEmail() {
        customerService.registerCustomer(
                "Jan",
                "Kowalski",
                "jan@example.com"
        );

        assertThrows(IllegalStateException.class, () ->
                customerService.registerCustomer(
                        "Adam",
                        "Nowak",
                        "jan@example.com"
                )
        );

        assertEquals(1, customerRepository.findAll().size());
    }

    @Test
    void shouldFindExistingCustomer() {
        Customer registeredCustomer = customerService.registerCustomer(
                "Jan",
                "Kowalski",
                "jan@example.com"
        );

        Customer foundCustomer =
                customerService.findCustomer(registeredCustomer.getId());

        assertEquals(registeredCustomer.getId(), foundCustomer.getId());
    }

    @Test
    void shouldThrowExceptionWhenCustomerDoesNotExist() {
        UUID unknownId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () ->
                customerService.findCustomer(unknownId)
        );
    }

    @Test
    void shouldReturnAllCustomers() {
        customerService.registerCustomer(
                "Jan",
                "Kowalski",
                "jan@example.com"
        );

        customerService.registerCustomer(
                "Adam",
                "Nowak",
                "adam@example.com"
        );

        assertEquals(2, customerService.getAllCustomers().size());
    }

    @Test
    void shouldReturnEmptyListWhenThereAreNoCustomers() {
        assertTrue(customerService.getAllCustomers().isEmpty());
    }
}
