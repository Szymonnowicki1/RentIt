package pl.rentit.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount) {

    public Money {
        if (amount == null) {
            throw new InvalidDomainDataException(
                    "Kwota nie może być pusta."
            );
        }

        if (amount.signum() < 0) {
            throw new InvalidDomainDataException(
                    "Kwota nie może być ujemna."
            );
        }

        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public static Money of(String amount) {
        return new Money(new BigDecimal(amount));
    }

    public Money multiply(long multiplier) {
        if (multiplier < 0) {
            throw new InvalidDomainDataException(
                    "Mnożnik nie może być ujemny."
            );
        }

        return new Money(
                amount.multiply(BigDecimal.valueOf(multiplier))
        );
    }

    public Money add(Money other) {
        if (other == null) {
            throw new InvalidDomainDataException(
                    "Kwota do dodania nie może być pusta."
            );
        }

        return new Money(amount.add(other.amount));
    }
}
