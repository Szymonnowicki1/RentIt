package pl.rentit.domain;

@FunctionalInterface
public interface EquipmentSpecification {

    boolean isSatisfiedBy(Equipment equipment);

    default EquipmentSpecification and(EquipmentSpecification other) {
        if (other == null) {
            throw new InvalidDomainDataException(
                    "Specyfikacja nie może być pusta."
            );
        }

        return equipment ->
                this.isSatisfiedBy(equipment)
                        && other.isSatisfiedBy(equipment);
    }

    default EquipmentSpecification or(EquipmentSpecification other) {
        if (other == null) {
            throw new InvalidDomainDataException(
                    "Specyfikacja nie może być pusta."
            );
        }

        return equipment ->
                this.isSatisfiedBy(equipment)
                        || other.isSatisfiedBy(equipment);
    }

    default EquipmentSpecification negate() {
        return equipment -> !this.isSatisfiedBy(equipment);
    }

    static EquipmentSpecification hasCategory(EquipmentCategory category) {
        if (category == null) {
            throw new InvalidDomainDataException(
                    "Kategoria sprzętu jest wymagana."
            );
        }

        return equipment ->
                equipment != null
                        && equipment.getCategory() == category;
    }

    static EquipmentSpecification hasMaximumDailyRate(Money maximumRate) {
        if (maximumRate == null) {
            throw new InvalidDomainDataException(
                    "Maksymalna cena jest wymagana."
            );
        }

        return equipment ->
                equipment != null
                        && equipment.getDailyRate()
                        .amount()
                        .compareTo(maximumRate.amount()) <= 0;
    }
}
