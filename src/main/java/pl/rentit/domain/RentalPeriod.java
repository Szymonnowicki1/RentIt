package pl.rentit.domain;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record RentalPeriod(
        LocalDate startDate,
        LocalDate endDate) {

    public RentalPeriod {
        if (startDate == null || endDate == null) {
            throw new InvalidDomainDataException(
                    "Daty wypożyczenia są wymagane."
            );
        }

        if (endDate.isBefore(startDate)) {
            throw new InvalidDomainDataException(
                    "Data zakończenia nie może być wcześniejsza od rozpoczęcia."
            );
        }

        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;

        if (days > 30) {
            throw new InvalidDomainDataException(
                    "Maksymalny okres wypożyczenia wynosi 30 dni."
            );
        }
    }

    public long getDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    public boolean contains(LocalDate date) {
        return !date.isBefore(startDate)
                && !date.isAfter(endDate);
    }
}
