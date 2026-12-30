package pl.rentit.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EquipmentTest {

    @Test
    void shouldCreateEquipmentWithValidData() {
        Equipment equipment = new Equipment(
                "Lenovo ThinkPad",
                EquipmentCategory.LAPTOP,
                Money.of("50.00")
        );

        assertNotNull(equipment.getId());
        assertEquals("Lenovo ThinkPad", equipment.getName());
        assertEquals(EquipmentCategory.LAPTOP, equipment.getCategory());
        assertEquals(EquipmentStatus.AVAILABLE, equipment.getStatus());
    }

    @Test
    void shouldRejectEmptyEquipmentName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Equipment(
                        "",
                        EquipmentCategory.LAPTOP,
                        Money.of("50.00")
                )
        );
    }

    @Test
    void shouldRejectNullCategory() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Equipment(
                        "Laptop",
                        null,
                        Money.of("50.00")
                )
        );
    }

    @Test
    void shouldRejectZeroDailyRate() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Equipment(
                        "Laptop",
                        EquipmentCategory.LAPTOP,
                        Money.of("0.00")
                )
        );
    }

    @Test
    void shouldMarkEquipmentAsRented() {
        Equipment equipment = createEquipment();

        equipment.markAsRented();

        assertEquals(EquipmentStatus.RENTED, equipment.getStatus());
        assertFalse(equipment.isAvailable());
    }

    @Test
    void shouldRejectRentingAlreadyRentedEquipment() {
        Equipment equipment = createEquipment();

        equipment.markAsRented();

        assertThrows(
                IllegalStateException.class,
                equipment::markAsRented
        );
    }

    @Test
    void shouldMarkEquipmentAsAvailableAfterReturn() {
        Equipment equipment = createEquipment();

        equipment.markAsRented();
        equipment.markAsAvailable();

        assertEquals(EquipmentStatus.AVAILABLE, equipment.getStatus());
        assertTrue(equipment.isAvailable());
    }

    private Equipment createEquipment() {
        return new Equipment(
                "Lenovo ThinkPad",
                EquipmentCategory.LAPTOP,
                Money.of("50.00")
        );
    }


    @Test
    void shouldAllowReturningEquipmentFromMaintenanceToAvailable() {
        Equipment equipment = new Equipment(
                "Laptop Lenovo",
                EquipmentCategory.LAPTOP,
                Money.of("100.00")
        );

        equipment.markAsMaintenance();

        equipment.markAsAvailable();

        assertEquals(EquipmentStatus.AVAILABLE, equipment.getStatus());
    }

}
