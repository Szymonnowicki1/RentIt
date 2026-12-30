package pl.rentit.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.rentit.domain.Customer;
import pl.rentit.domain.CustomerRepository;
import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentCategory;
import pl.rentit.domain.EquipmentRepository;
import pl.rentit.domain.Money;
import pl.rentit.domain.Rental;
import pl.rentit.domain.RentalPeriod;
import pl.rentit.infrastructure.CustomerRepositoryInMemory;
import pl.rentit.infrastructure.EquipmentRepositoryInMemory;
import pl.rentit.infrastructure.RentalRepositoryInMemory;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RentalServiceTest {

    private CustomerRepositoryInMemory customerRepository;
    private EquipmentRepositoryInMemory equipmentRepository;
    private RentalRepositoryInMemory rentalRepository;
    private RentalService rentalService;

    private Customer customer;
    private Equipment equipment;

    @BeforeEach
    void setUp() {
        customerRepository = new CustomerRepositoryInMemory();
        equipmentRepository = new EquipmentRepositoryInMemory();
        rentalRepository = new RentalRepositoryInMemory();

        rentalService = new RentalService(
                customerRepository,
                equipmentRepository,
                rentalRepository
        );

        customer = new Customer(
                "Jan",
                "Kowalski",
                "jan@example.com"
        );

        equipment = new Equipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        customerRepository.save(customer);
        equipmentRepository.save(equipment);
    }

    private RentalPeriod createPeriod() {
        LocalDate start = LocalDate.now().plusDays(1);

        return new RentalPeriod(
                start,
                start.plusDays(2)
        );
    }

    @Test
    void shouldRentEquipment() {
        Rental rental = rentalService.rentEquipment(
                customer.getId(),
                equipment.getId(),
                createPeriod()
        );

        assertNotNull(rental);
        assertTrue(rental.isActive());
        assertFalse(equipment.isAvailable());
        assertEquals(1, rentalService.getAllRentals().size());
    }

    @Test
    void shouldNotRentEquipmentWhenCustomerDoesNotExist() {
        UUID unknownCustomerId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () ->
                rentalService.rentEquipment(
                        unknownCustomerId,
                        equipment.getId(),
                        createPeriod()
                )
        );

        assertTrue(equipment.isAvailable());
        assertTrue(rentalService.getAllRentals().isEmpty());
    }

    @Test
    void shouldNotRentEquipmentWhenEquipmentDoesNotExist() {
        UUID unknownEquipmentId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () ->
                rentalService.rentEquipment(
                        customer.getId(),
                        unknownEquipmentId,
                        createPeriod()
                )
        );

        assertTrue(rentalService.getAllRentals().isEmpty());
    }

    @Test
    void shouldReturnEquipment() {
        Rental rental = rentalService.rentEquipment(
                customer.getId(),
                equipment.getId(),
                createPeriod()
        );

        rentalService.returnEquipment(
                rental.getId(),
                LocalDate.now().plusDays(3)
        );

        assertFalse(rental.isActive());
        assertTrue(equipment.isAvailable());
    }

    @Test
    void shouldCancelRental() {
        Rental rental = rentalService.rentEquipment(
                customer.getId(),
                equipment.getId(),
                createPeriod()
        );

        rentalService.cancelRental(rental.getId());

        assertFalse(rental.isActive());
        assertTrue(equipment.isAvailable());
    }

    @Test
    void shouldReturnAllRentals() {
        rentalService.rentEquipment(
                customer.getId(),
                equipment.getId(),
                createPeriod()
        );

        assertEquals(1, rentalService.getAllRentals().size());
    }

    @Test
    void shouldReturnActiveRentals() {
        rentalService.rentEquipment(
                customer.getId(),
                equipment.getId(),
                createPeriod()
        );

        assertEquals(1, rentalService.getActiveRentals().size());
    }

    @Test
    void shouldReturnCustomerRentalHistory() {
        rentalService.rentEquipment(
                customer.getId(),
                equipment.getId(),
                createPeriod()
        );

        assertEquals(
                1,
                rentalService.getCustomerRentalHistory(customer.getId()).size()
        );

        assertTrue(
                rentalService.getCustomerRentalHistory(UUID.randomUUID()).isEmpty()
        );
    }


    @Test
    void shouldUseCustomPricingStrategy() {
        RentalService customPricingService = new RentalService(
                customerRepository,
                equipmentRepository,
                rentalRepository,
                (item, period) -> Money.of("50.00")
        );

        Rental rental = customPricingService.rentEquipment(
                customer.getId(),
                equipment.getId(),
                createPeriod()
        );

        assertEquals(
                Money.of("50.00"),
                rental.getTotalCost()
        );
    }

}
