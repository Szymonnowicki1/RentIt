package pl.rentit.application;

import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentCategory;
import pl.rentit.domain.EquipmentRepository;
import pl.rentit.domain.EquipmentSpecification;
import pl.rentit.domain.InvalidDomainDataException;
import pl.rentit.domain.Money;

import java.util.List;
import java.util.UUID;

public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    public EquipmentService(EquipmentRepository equipmentRepository) {
        if (equipmentRepository == null) {
            throw new InvalidDomainDataException(
                    "Repozytorium sprzętu jest wymagane."
            );
        }

        this.equipmentRepository = equipmentRepository;
    }

    public Equipment addEquipment(
            String name,
            EquipmentCategory category,
            Money dailyRate) {

        Equipment equipment = new Equipment(
                name,
                category,
                dailyRate
        );

        equipmentRepository.save(equipment);

        return equipment;
    }

    public Equipment findEquipment(UUID id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Nie znaleziono sprzętu."
                ));
    }

    public List<Equipment> getAllEquipment() {
        return equipmentRepository.findAll();
    }

    public List<Equipment> getAvailableEquipment() {
        return equipmentRepository.findAvailable();
    }

    public List<Equipment> searchAvailableEquipment(
            EquipmentSpecification specification) {

        if (specification == null) {
            throw new InvalidDomainDataException(
                    "Specyfikacja wyszukiwania jest wymagana."
            );
        }

        return equipmentRepository.findAvailable()
                .stream()
                .filter(specification::isSatisfiedBy)
                .toList();
    }

    public void removeEquipment(UUID id) {
        Equipment equipment = findEquipment(id);

        if (!equipment.isAvailable()) {
            throw new IllegalStateException(
                    "Nie można usunąć sprzętu, który nie jest dostępny."
            );
        }

        equipmentRepository.deleteById(id);
    }
}
