package pl.rentit.infrastructure;

import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class EquipmentRepositoryInMemory implements EquipmentRepository {

    private final Map<UUID, Equipment> equipmentItems = new HashMap<>();

    @Override
    public void save(Equipment equipment) {
        if (equipment == null) {
            throw new IllegalArgumentException(
                    "Sprzęt nie może być pusty."
            );
        }

        equipmentItems.put(equipment.getId(), equipment);
    }

    @Override
    public Optional<Equipment> findById(UUID id) {
        return Optional.ofNullable(equipmentItems.get(id));
    }

    @Override
    public List<Equipment> findAll() {
        return new ArrayList<>(equipmentItems.values());
    }

    @Override
    public List<Equipment> findAvailable() {
        return equipmentItems.values().stream()
                .filter(Equipment::isAvailable)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        equipmentItems.remove(id);
    }
}
