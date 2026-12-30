package pl.rentit.domain;

public interface RentalPricingStrategy {

    Money calculateTotal(Equipment equipment, RentalPeriod period);
}
