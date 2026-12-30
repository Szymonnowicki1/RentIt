package pl.rentit.application;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentCategory;
import pl.rentit.domain.Money;
import pl.rentit.infrastructure.EquipmentRepositoryInMemory;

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
}
