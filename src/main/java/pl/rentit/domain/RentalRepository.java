package pl.rentit.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RentalRepository {

    void save(Rental rental);

    Optional<Rental> findById(UUID id);

    List<Rental> findAll();

    List<Rental> findActive();

    List<Rental> findByCustomerId(UUID customerId);
}
