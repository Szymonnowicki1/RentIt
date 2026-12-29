package pl.rentit.infrastructure;

import pl.rentit.domain.Rental;
import pl.rentit.domain.RentalRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class RentalRepositoryInMemory implements RentalRepository {

    private final Map<UUID, Rental> rentals = new HashMap<>();

    @Override
    public void save(Rental rental) {
        if (rental == null) {
            throw new IllegalArgumentException(
                    "Wypożyczenie nie może być puste."
            );
        }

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
        if (customerId == null) {
            return List.of();
        }

        return rentals.values().stream()
                .filter(rental ->
                        rental.getCustomer().getId().equals(customerId)
                )
                .toList();
    }
}
