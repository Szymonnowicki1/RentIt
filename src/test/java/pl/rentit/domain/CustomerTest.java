package pl.rentit.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void shouldCreateCustomerWithValidData() {
        Customer customer = new Customer(
                "Jan",
                "Kowalski",
                "jan@test.pl"
        );

        assertNotNull(customer.getId());
        assertEquals("Jan", customer.getFirstName());
        assertEquals("Kowalski", customer.getLastName());
        assertEquals("jan@test.pl", customer.getEmail());
        assertTrue(customer.isActive());
    }

    @Test
    void shouldNormalizeEmailToLowerCase() {
        Customer customer = new Customer(
                "Anna",
                "Nowak",
                "ANNA@TEST.PL"
        );

        assertEquals("anna@test.pl", customer.getEmail());
    }

    @Test
    void shouldRejectEmptyFirstName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Customer("", "Kowalski", "jan@test.pl")
        );
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Customer("Jan", "Kowalski", "invalid-email")
        );
    }

    @Test
    void shouldDeactivateCustomer() {
        Customer customer = new Customer(
                "Jan",
                "Kowalski",
                "jan@test.pl"
        );

        customer.deactivate();

        assertFalse(customer.isActive());
    }

    @Test
    void shouldActivateCustomer() {
        Customer customer = new Customer(
                "Jan",
                "Kowalski",
                "jan@test.pl"
        );

        customer.deactivate();
        customer.activate();

        assertTrue(customer.isActive());
    }
}
