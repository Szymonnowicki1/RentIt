package pl.rentit.domain;

import java.util.UUID;

public class Equipment implements Identifiable {

    private final UUID id;
    private final String name;
    private final EquipmentCategory category;
    private final Money dailyRate;

    private EquipmentStatus status;

    public Equipment(
            String name,
            EquipmentCategory category,
            Money dailyRate) {

        if (name == null || name.isBlank()) {
            throw new InvalidDomainDataException(
                    "Nazwa sprzętu nie może być pusta."
            );
        }

        if (category == null) {
            throw new InvalidDomainDataException(
                    "Kategoria sprzętu jest wymagana."
            );
        }

        if (dailyRate == null ||
                dailyRate.amount().signum() <= 0) {
            throw new InvalidDomainDataException(
                    "Cena za dzień musi być większa od zera."
            );
        }

        this.id = UUID.randomUUID();
        this.name = name.trim();
        this.category = category;
        this.dailyRate = dailyRate;
        this.status = EquipmentStatus.AVAILABLE;
    }

    public void markAsRented() {
        if (status != EquipmentStatus.AVAILABLE) {
            throw new InvalidEquipmentStateException(
                    "Sprzęt nie jest dostępny do wypożyczenia."
            );
        }

        status = EquipmentStatus.RENTED;
    }

    public void markAsAvailable() {
        if (status != EquipmentStatus.RENTED
                && status != EquipmentStatus.MAINTENANCE) {
            throw new InvalidEquipmentStateException(
                    "Sprzęt nie jest wypożyczony ani w konserwacji."
            );
        }

        status = EquipmentStatus.AVAILABLE;
    }

    public void markAsMaintenance() {
        if (status != EquipmentStatus.AVAILABLE) {
            throw new InvalidEquipmentStateException(
                    "Nie można zmienić statusu sprzętu."
            );
        }

        status = EquipmentStatus.MAINTENANCE;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public EquipmentCategory getCategory() {
        return category;
    }

    public Money getDailyRate() {
        return dailyRate;
    }

    public EquipmentStatus getStatus() {
        return status;
    }

    public boolean isAvailable() {
        return status == EquipmentStatus.AVAILABLE;
    }
}
