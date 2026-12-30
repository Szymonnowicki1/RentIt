package pl.rentit.infrastructure;

import pl.rentit.domain.Rental;
import pl.rentit.domain.RentalRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class RentalRepositoryInMemory implements RentalRepository {

    private final HashMap<UUID, Rental> rentals = new HashMap<>();

    @Override
    public void save(Rental rental) {
        rental = EntityValidator.requireValid(rental);
        rentals.put(rental.getId(), rental);
    }

    @Override
    public Optional<Rental> findById(UUID id) {
        return Optional.ofNullable(rentals.get(id));
    }

    @Override
    public List<Rental> findAll() {
        return new ArrayList<>(rentals.values());
    }

    @Override
    public List<Rental> findActive() {
        return rentals.values().stream()
                .filter(Rental::isActive)
                .toList();
    }

    @Override
    public List<Rental> findByCustomerId(UUID customerId) {
        return rentals.values().stream()
                .filter(rental ->
                        rental.getCustomer().getId().equals(customerId)
                )
                .toList();
    }

    public void deleteById(UUID id) {
        rentals.remove(id);
    }
}
