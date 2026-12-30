package pl.rentit.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RentalBddTest {

    @Test
    void shouldCreateRentalForActiveCustomerAndAvailableEquipment() {
        Customer customer = new Customer(
                "Jan",
                "Kowalski",
                "jan.bdd@example.com"
        );

        Equipment equipment = new Equipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        RentalPeriod period = new RentalPeriod(
                LocalDate.of(2027, 1, 10),
                LocalDate.of(2027, 1, 12)
        );

        Rental rental = Rental.create(customer, equipment, period);

        assertNotNull(rental);
        assertEquals(RentalStatus.ACTIVE, rental.getStatus());
        assertEquals(EquipmentStatus.RENTED, equipment.getStatus());
    }

    @Test
    void shouldRejectRentalForInactiveCustomer() {
        Customer customer = new Customer(
                "Anna",
                "Nowak",
                "anna.bdd@example.com"
        );

        customer.deactivate();

        Equipment equipment = new Equipment(
                "Canon EOS",
                EquipmentCategory.CAMERA,
                Money.of("80.00")
        );

        RentalPeriod period = new RentalPeriod(
                LocalDate.of(2027, 1, 10),
                LocalDate.of(2027, 1, 12)
        );

        assertThrows(InvalidRentalStateException.class, () ->
                Rental.create(customer, equipment, period)
        );

        assertTrue(equipment.isAvailable());
    }

    @Test
    void shouldRejectRentalWhenEquipmentIsUnavailable() {
        Customer customer = new Customer(
                "Piotr",
                "Wiśniewski",
                "piotr.bdd@example.com"
        );

        Equipment equipment = new Equipment(
                "PlayStation 5",
                EquipmentCategory.CONSOLE,
                Money.of("50.00")
        );

        equipment.markAsRented();

        RentalPeriod period = new RentalPeriod(
                LocalDate.of(2027, 1, 10),
                LocalDate.of(2027, 1, 12)
        );

        assertThrows(InvalidRentalStateException.class, () ->
                Rental.create(customer, equipment, period)
        );

        assertEquals(EquipmentStatus.RENTED, equipment.getStatus());
    }
}
