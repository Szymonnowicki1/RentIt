
# Scenariusze BDD – RentIt

## Scenariusz 1 – Wypożyczenie dostępnego sprzętu

**Zakładając, że:**
- klient jest aktywny,
- sprzęt jest dostępny,
- okres wypożyczenia jest prawidłowy.

**Kiedy:**
- klient wypożycza sprzęt.

**Wtedy:**
- zostaje utworzone wypożyczenie o statusie ACTIVE,
- status sprzętu zmienia się na RENTED.

Test JUnit 5:
`shouldCreateRentalForActiveCustomerAndAvailableEquipment`

## Scenariusz 2 – Próba wypożyczenia przez nieaktywnego klienta

**Zakładając, że:**
- klient jest nieaktywny,
- sprzęt jest dostępny,
- okres wypożyczenia jest prawidłowy.

**Kiedy:**
- podejmowana jest próba utworzenia wypożyczenia.

**Wtedy:**
- operacja zostaje zablokowana,
- zostaje rzucony InvalidRentalStateException,
- sprzęt pozostaje dostępny.

Test JUnit 5:
`shouldRejectRentalForInactiveCustomer`

## Scenariusz 3 – Próba wypożyczenia niedostępnego sprzętu

**Zakładając, że:**
- klient jest aktywny,
- sprzęt ma status RENTED,
- okres wypożyczenia jest prawidłowy.

**Kiedy:**
- podejmowana jest próba utworzenia kolejnego wypożyczenia.

**Wtedy:**
- operacja zostaje zablokowana,
- zostaje rzucony InvalidRentalStateException,
- nie powstaje kolejne wypożyczenie.

Test JUnit 5:
`shouldRejectRentalWhenEquipmentIsUnavailable`
