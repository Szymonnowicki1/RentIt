package pl.rentit.infrastructure;

import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class EquipmentRepositoryInMemory implements EquipmentRepository {

    private final HashMap<UUID, Equipment> equipmentMap = new HashMap<>();

    @Override
    public void save(Equipment equipment) {
        equipment = EntityValidator.requireValid(equipment);
        equipmentMap.put(equipment.getId(), equipment);
    }

    @Override
    public Optional<Equipment> findById(UUID id) {
        return Optional.ofNullable(equipmentMap.get(id));
    }

    @Override
    public List<Equipment> findAll() {
        return new ArrayList<>(equipmentMap.values());
    }

    @Override
    public List<Equipment> findAvailable() {
        return equipmentMap.values().stream()
                .filter(Equipment::isAvailable)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        equipmentMap.remove(id);
    }
}
