package pl.rentit.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EquipmentRepository {

    void save(Equipment equipment);

    Optional<Equipment> findById(UUID id);

    List<Equipment> findAll();

    List<Equipment> findAvailable();

    void deleteById(UUID id);
}
