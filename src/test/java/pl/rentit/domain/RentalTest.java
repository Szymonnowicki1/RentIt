package pl.rentit.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

import pl.rentit.domain.InvalidDomainDataException;
class RentalTest {

    private Customer createCustomer() {
        return new Customer(
                "Jan",
                "Kowalski",
                "jan@test.pl"
        );
    }

    private Equipment createEquipment() {
        return new Equipment(
                "Lenovo ThinkPad",
                EquipmentCategory.LAPTOP,
                Money.of("50.00")
        );
    }

    private RentalPeriod createPeriod() {
        LocalDate start = LocalDate.now().plusDays(1);

        return new RentalPeriod(
                start,
                start.plusDays(2)
        );
    }

    @Test
    void shouldCreateRentalWithValidData() {
        Customer customer = createCustomer();
        Equipment equipment = createEquipment();

        Rental rental = Rental.create(
                customer,
                equipment,
                createPeriod()
        );

        assertNotNull(rental.getId());
        assertEquals(RentalStatus.ACTIVE, rental.getStatus());
        assertEquals(Money.of("150.00"), rental.getTotalCost());
        assertEquals(EquipmentStatus.RENTED, equipment.getStatus());
    }

    @Test
    void shouldRejectInactiveCustomer() {
        Customer customer = createCustomer();
        customer.deactivate();

        Equipment equipment = createEquipment();

        assertThrows(
                IllegalStateException.class,
                () -> Rental.create(
                        customer,
                        equipment,
                        createPeriod()
                )
        );
    }

    @Test
    void shouldRejectUnavailableEquipment() {
        Customer customer = createCustomer();
        Equipment equipment = createEquipment();

        equipment.markAsRented();

        assertThrows(
                IllegalStateException.class,
                () -> Rental.create(
                        customer,
                        equipment,
                        createPeriod()
                )
        );
    }

    @Test
    void shouldCompleteRentalAndMakeEquipmentAvailable() {
        Equipment equipment = createEquipment();

        Rental rental = Rental.create(
                createCustomer(),
                equipment,
                createPeriod()
        );

        rental.complete(LocalDate.now().plusDays(2));

        assertEquals(RentalStatus.COMPLETED, rental.getStatus());
        assertEquals(
                EquipmentStatus.AVAILABLE,
                equipment.getStatus()
        );
        assertNotNull(rental.getReturnedAt());
    }

    @Test
    void shouldRejectCompletingRentalTwice() {
        Equipment equipment = createEquipment();

        Rental rental = Rental.create(
                createCustomer(),
                equipment,
                createPeriod()
        );

        rental.complete(LocalDate.now().plusDays(2));

        assertThrows(
                IllegalStateException.class,
                () -> rental.complete(LocalDate.now().plusDays(3))
        );
    }

    @Test
    void shouldCancelRentalAndMakeEquipmentAvailable() {
        Equipment equipment = createEquipment();

        Rental rental = Rental.create(
                createCustomer(),
                equipment,
                createPeriod()
        );

        rental.cancel();

        assertEquals(RentalStatus.CANCELLED, rental.getStatus());
        assertEquals(
                EquipmentStatus.AVAILABLE,
                equipment.getStatus()
        );
    }

    @Test
    void shouldRejectCancellingCompletedRental() {
        Equipment equipment = createEquipment();

        Rental rental = Rental.create(
                createCustomer(),
                equipment,
                createPeriod()
        );

        rental.complete(LocalDate.now().plusDays(2));

        assertThrows(
                IllegalStateException.class,
                rental::cancel
        );
    }

    @Test
    void shouldRejectPricingStrategyReturningNull() {
        Customer testCustomer = new Customer(
                "Jan",
                "Kowalski",
                "jan.test@example.com"
        );

        Equipment testEquipment = new Equipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        RentalPeriod testPeriod = new RentalPeriod(
                LocalDate.of(2027, 1, 10),
                LocalDate.of(2027, 1, 12)
        );

        assertThrows(InvalidDomainDataException.class, () ->
                Rental.create(
                        testCustomer,
                        testEquipment,
                        testPeriod,
                        (item, rentalPeriod) -> null
                )
        );

        assertTrue(testEquipment.isAvailable());
    }
}
