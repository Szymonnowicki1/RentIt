package pl.rentit.domain;

public class StandardRentalPricingStrategy
        implements RentalPricingStrategy {

    @Override
    public Money calculateTotal(Equipment equipment, RentalPeriod period) {
        if (equipment == null || period == null) {
            throw new InvalidDomainDataException(
                    "Sprzęt i okres wypożyczenia są wymagane."
            );
        }

        return equipment.getDailyRate()
                .multiply(period.getDays());
    }
}
