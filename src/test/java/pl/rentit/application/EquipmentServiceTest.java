
package pl.rentit.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentCategory;
import pl.rentit.domain.EquipmentSpecification;
import pl.rentit.domain.InvalidDomainDataException;
import pl.rentit.domain.Money;
import pl.rentit.infrastructure.EquipmentRepositoryInMemory;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EquipmentServiceTest {

    private EquipmentRepositoryInMemory equipmentRepository;
    private EquipmentService equipmentService;

    @BeforeEach
    void setUp() {
        equipmentRepository = new EquipmentRepositoryInMemory();
        equipmentService = new EquipmentService(equipmentRepository);
    }

    @Test
    void shouldAddEquipment() {
        Equipment equipment = equipmentService.addEquipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        assertNotNull(equipment);
        assertEquals("Laptop Lenovo", equipment.getName());
        assertTrue(equipment.isAvailable());
        assertEquals(1, equipmentRepository.findAll().size());
    }

    @Test
    void shouldFindExistingEquipment() {
        Equipment addedEquipment = equipmentService.addEquipment(
                "Canon EOS",
                EquipmentCategory.CAMERA,
                Money.of("80.00")
        );

        Equipment foundEquipment =
                equipmentService.findEquipment(addedEquipment.getId());

        assertEquals(addedEquipment.getId(), foundEquipment.getId());
    }

    @Test
    void shouldThrowExceptionWhenEquipmentDoesNotExist() {
        UUID unknownId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () ->
                equipmentService.findEquipment(unknownId)
        );
    }

    @Test
    void shouldReturnAllEquipment() {
        equipmentService.addEquipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        equipmentService.addEquipment(
                "Canon EOS",
                EquipmentCategory.CAMERA,
                Money.of("80.00")
        );

        assertEquals(2, equipmentService.getAllEquipment().size());
    }

    @Test
    void shouldReturnOnlyAvailableEquipment() {
        Equipment availableEquipment = equipmentService.addEquipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        Equipment rentedEquipment = equipmentService.addEquipment(
                "PlayStation 5",
                EquipmentCategory.CONSOLE,
                Money.of("50.00")
        );

        rentedEquipment.markAsRented();

        assertEquals(1, equipmentService.getAvailableEquipment().size());
        assertTrue(
                equipmentService.getAvailableEquipment()
                        .contains(availableEquipment)
        );
    }

    @Test
    void shouldRemoveAvailableEquipment() {
        Equipment equipment = equipmentService.addEquipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        equipmentService.removeEquipment(equipment.getId());

        assertTrue(equipmentRepository.findAll().isEmpty());
    }

    @Test
    void shouldNotRemoveRentedEquipment() {
        Equipment equipment = equipmentService.addEquipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        equipment.markAsRented();

        assertThrows(IllegalStateException.class, () ->
                equipmentService.removeEquipment(equipment.getId())
        );

        assertEquals(1, equipmentRepository.findAll().size());
    }

    @Test
    void shouldReturnEmptyListWhenThereIsNoEquipment() {
        assertTrue(equipmentService.getAllEquipment().isEmpty());
        assertTrue(equipmentService.getAvailableEquipment().isEmpty());
    }

    @Test
    void shouldFindAvailableLaptopsWithinMaximumDailyRate() {
        Equipment cheapLaptop = equipmentService.addEquipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("80.00")
        );

        equipmentService.addEquipment(
                "Laptop Dell",
                EquipmentCategory.LAPTOP,
                Money.of("150.00")
        );

        equipmentService.addEquipment(
                "Canon EOS",
                EquipmentCategory.CAMERA,
                Money.of("70.00")
        );

        Equipment rentedLaptop = equipmentService.addEquipment(
                "Laptop HP",
                EquipmentCategory.LAPTOP,
                Money.of("60.00")
        );

        rentedLaptop.markAsRented();

        EquipmentSpecification specification =
                EquipmentSpecification.hasCategory(EquipmentCategory.LAPTOP)
                        .and(EquipmentSpecification.hasMaximumDailyRate(
                                Money.of("100.00")
                        ));

        List<Equipment> results =
                equipmentService.searchAvailableEquipment(specification);

        assertEquals(1, results.size());
        assertTrue(results.contains(cheapLaptop));
    }

    @Test
    void shouldReturnEquipmentMatchingEitherSpecification() {
        Equipment laptop = equipmentService.addEquipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("120.00")
        );

        Equipment camera = equipmentService.addEquipment(
                "Canon EOS",
                EquipmentCategory.CAMERA,
                Money.of("80.00")
        );

        equipmentService.addEquipment(
                "PlayStation 5",
                EquipmentCategory.CONSOLE,
                Money.of("150.00")
        );

        EquipmentSpecification specification =
                EquipmentSpecification.hasCategory(EquipmentCategory.LAPTOP)
                        .or(EquipmentSpecification.hasCategory(
                                EquipmentCategory.CAMERA
                        ));

        List<Equipment> results =
                equipmentService.searchAvailableEquipment(specification);

        assertEquals(2, results.size());
        assertTrue(results.contains(laptop));
        assertTrue(results.contains(camera));
    }

    @Test
    void shouldRejectNullSpecification() {
        assertThrows(InvalidDomainDataException.class, () ->
                equipmentService.searchAvailableEquipment(null)
        );
    }
}
