
# RentIt

## Opis projektu

RentIt to konsolowa aplikacja napisana w języku Java 21,
umożliwiająca zarządzanie wypożyczalnią sprzętu.

Aplikacja pozwala zarządzać klientami, sprzętem oraz wypożyczeniami.
Zawiera reguły biznesowe dotyczące dostępności sprzętu,
aktywności klientów, okresów wypożyczenia i naliczania kosztów.

## Technologie

- Java 21
- Maven
- JUnit 5
- Git

## Wymagania

- JDK 21 lub nowszy
- IntelliJ IDEA lub inne środowisko obsługujące Maven

## Architektura

Projekt wykorzystuje podział na cztery warstwy:

- `domain` – encje, obiekty wartości, reguły biznesowe,
  interfejsy repozytoriów i specyfikacje.
- `application` – serwisy realizujące przypadki użycia.
- `infrastructure` – implementacje repozytoriów przechowujące dane w pamięci.
- `ui` – konsolowy interfejs użytkownika oraz konfiguracja aplikacji.

## Uruchomienie aplikacji

1. Otwórz projekt w IntelliJ IDEA.
2. Poczekaj na załadowanie zależności Maven.
3. Otwórz klasę:

   `src/main/java/pl/rentit/ui/Main.java`

4. Uruchom metodę `main()`.

## Uruchamianie testów

W IntelliJ IDEA:

1. Otwórz panel Maven.
2. Rozwiń `Lifecycle`.
3. Uruchom `test`.

Testy jednostkowe są napisane w JUnit 5.

## Zastosowane rozwiązania

Projekt wykorzystuje:

- elementy Domain-Driven Design,
- zasady SOLID,
- wzorzec Repository,
- wzorzec Factory Method,
- wzorzec Strategy,
- wzorzec Specification,
- programowanie generyczne,
- testy jednostkowe JUnit 5,
- scenariusze BDD,
- cykl TDD.

## Dokumentacja dodatkowa

Dodatkowe opisy znajdują się w folderze `docs`:

- `SOLID.md` – zastosowanie zasad SOLID.
- `BDD.md` – scenariusze zachowania aplikacji.
