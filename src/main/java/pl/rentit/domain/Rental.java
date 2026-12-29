package pl.rentit.domain;

import java.time.LocalDate;
import java.util.UUID;

public class Rental {

    private final UUID id;
    private final Customer customer;
    private final Equipment equipment;
    private final RentalPeriod period;
    private final Money totalCost;

    private RentalStatus status;
    private LocalDate returnedAt;

    private Rental(
            Customer customer,
            Equipment equipment,
            RentalPeriod period) {

        this.id = UUID.randomUUID();
        this.customer = customer;
        this.equipment = equipment;
        this.period = period;

        this.totalCost = equipment.getDailyRate()
                .multiply(period.getDays());

        this.status = RentalStatus.ACTIVE;
    }

    public static Rental create(
            Customer customer,
            Equipment equipment,
            RentalPeriod period) {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Klient jest wymagany."
            );
        }

        if (!customer.isActive()) {
            throw new IllegalStateException(
                    "Nieaktywny klient nie może wypożyczyć sprzętu."
            );
        }

        if (equipment == null) {
            throw new IllegalArgumentException(
                    "Sprzęt jest wymagany."
            );
        }

        if (!equipment.isAvailable()) {
            throw new IllegalStateException(
                    "Sprzęt nie jest dostępny."
            );
        }

        if (period == null) {
            throw new IllegalArgumentException(
                    "Okres wypożyczenia jest wymagany."
            );
        }

        equipment.markAsRented();

        return new Rental(customer, equipment, period);
    }

    public void complete(LocalDate returnDate) {
        if (status != RentalStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Można zakończyć tylko aktywne wypożyczenie."
            );
        }

        if (returnDate == null) {
            throw new IllegalArgumentException(
                    "Data zwrotu jest wymagana."
            );
        }

        if (returnDate.isBefore(period.startDate())) {
            throw new IllegalArgumentException(
                    "Data zwrotu nie może być wcześniejsza od rozpoczęcia."
            );
        }

        equipment.markAsAvailable();

        this.returnedAt = returnDate;
        this.status = RentalStatus.COMPLETED;
    }

    public void cancel() {
        if (status != RentalStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Można anulować tylko aktywne wypożyczenie."
            );
        }

        equipment.markAsAvailable();
        this.status = RentalStatus.CANCELLED;
    }

    public UUID getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public RentalPeriod getPeriod() {
        return period;
    }

    public Money getTotalCost() {
        return totalCost;
    }

    public RentalStatus getStatus() {
        return status;
    }

    public LocalDate getReturnedAt() {
        return returnedAt;
    }

    public boolean isActive() {
        return status == RentalStatus.ACTIVE;
    }
}
