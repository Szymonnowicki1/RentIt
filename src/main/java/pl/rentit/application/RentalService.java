package pl.rentit.application;

import pl.rentit.domain.Customer;
import pl.rentit.domain.CustomerRepository;
import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentRepository;
import pl.rentit.domain.Rental;
import pl.rentit.domain.RentalPeriod;
import pl.rentit.domain.RentalRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class RentalService {

    private final CustomerRepository customerRepository;
    private final EquipmentRepository equipmentRepository;
    private final RentalRepository rentalRepository;

    public RentalService(
            CustomerRepository customerRepository,
            EquipmentRepository equipmentRepository,
            RentalRepository rentalRepository) {

        if (customerRepository == null
                || equipmentRepository == null
                || rentalRepository == null) {
            throw new IllegalArgumentException(
                    "Wszystkie repozytoria są wymagane."
            );
        }

        this.customerRepository = customerRepository;
        this.equipmentRepository = equipmentRepository;
        this.rentalRepository = rentalRepository;
    }

    public Rental rentEquipment(
            UUID customerId,
            UUID equipmentId,
            RentalPeriod period) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Nie znaleziono klienta."
                ));

        Equipment equipment = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Nie znaleziono sprzętu."
                ));

        Rental rental = Rental.create(
                customer,
                equipment,
                period
        );

        rentalRepository.save(rental);
        equipmentRepository.save(equipment);

        return rental;
    }

    public void returnEquipment(UUID rentalId, LocalDate returnDate) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Nie znaleziono wypożyczenia."
                ));

        rental.complete(returnDate);

        equipmentRepository.save(rental.getEquipment());
        rentalRepository.save(rental);
    }

    public void cancelRental(UUID rentalId) {
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Nie znaleziono wypożyczenia."
                ));

        rental.cancel();

        equipmentRepository.save(rental.getEquipment());
        rentalRepository.save(rental);
    }

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    public List<Rental> getActiveRentals() {
        return rentalRepository.findActive();
    }

    public List<Rental> getCustomerRentalHistory(UUID customerId) {
        return rentalRepository.findByCustomerId(customerId);
    }
}
