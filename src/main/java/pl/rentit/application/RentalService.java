package pl.rentit.application;

import pl.rentit.domain.Customer;
import pl.rentit.domain.CustomerRepository;
import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentRepository;
import pl.rentit.domain.InvalidDomainDataException;
import pl.rentit.domain.Rental;
import pl.rentit.domain.RentalPeriod;
import pl.rentit.domain.RentalPricingStrategy;
import pl.rentit.domain.RentalRepository;
import pl.rentit.domain.StandardRentalPricingStrategy;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class RentalService {

    private final CustomerRepository customerRepository;
    private final EquipmentRepository equipmentRepository;
    private final RentalRepository rentalRepository;
    private final RentalPricingStrategy pricingStrategy;

    public RentalService(
            CustomerRepository customerRepository,
            EquipmentRepository equipmentRepository,
            RentalRepository rentalRepository) {

        this(
                customerRepository,
                equipmentRepository,
                rentalRepository,
                new StandardRentalPricingStrategy()
        );
    }

    public RentalService(
            CustomerRepository customerRepository,
            EquipmentRepository equipmentRepository,
            RentalRepository rentalRepository,
            RentalPricingStrategy pricingStrategy) {

        if (customerRepository == null
                || equipmentRepository == null
                || rentalRepository == null
                || pricingStrategy == null) {
            throw new InvalidDomainDataException(
                    "Wszystkie repozytoria i strategia cenowa są wymagane."
            );
        }

        this.customerRepository = customerRepository;
        this.equipmentRepository = equipmentRepository;
        this.rentalRepository = rentalRepository;
        this.pricingStrategy = pricingStrategy;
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
                period,
                pricingStrategy
        );

        rentalRepository.save(rental);
        equipmentRepository.save(equipment);

        return rental;
    }

    public void returnEquipment(UUID rentalId, LocalDate returnDate) {
        Rental rental = findRental(rentalId);

        rental.complete(returnDate);

        saveRentalAndEquipment(rental);
    }

    public void cancelRental(UUID rentalId) {
        Rental rental = findRental(rentalId);

        rental.cancel();

        saveRentalAndEquipment(rental);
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

    private Rental findRental(UUID rentalId) {
        return rentalRepository.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Nie znaleziono wypożyczenia."
                ));
    }

    private void saveRentalAndEquipment(Rental rental) {
        equipmentRepository.save(rental.getEquipment());
        rentalRepository.save(rental);
    }
}
