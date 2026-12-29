package pl.rentit.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    void shouldCreateMoneyWithValidAmount() {
        Money money = Money.of("50.00");

        assertEquals(0, money.amount().compareTo(
                new java.math.BigDecimal("50.00")
        ));
    }

    @Test
    void shouldRoundAmountToTwoDecimalPlaces() {
        Money money = Money.of("50.567");

        assertEquals(
                0,
                money.amount().compareTo(
                        new java.math.BigDecimal("50.57")
                )
        );
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Money.of("-10.00")
        );
    }

    @Test
    void shouldRejectNullAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Money(null)
        );
    }

    @Test
    void shouldMultiplyMoney() {
        Money money = Money.of("50.00");

        Money result = money.multiply(3);

        assertEquals(
                0,
                result.amount().compareTo(
                        new java.math.BigDecimal("150.00")
                )
        );
    }

    @Test
    void shouldAddMoney() {
        Money first = Money.of("50.00");
        Money second = Money.of("25.50");

        Money result = first.add(second);

        assertEquals(
                0,
                result.amount().compareTo(
                        new java.math.BigDecimal("75.50")
                )
        );
    }

    @Test
    void shouldRejectNegativeMultiplier() {
        Money money = Money.of("50.00");

        assertThrows(
                IllegalArgumentException.class,
                () -> money.multiply(-2)
        );
    }
}
