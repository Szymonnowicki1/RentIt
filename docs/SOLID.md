
# Zastosowanie zasad SOLID w projekcie RentIt

## 1. Single Responsibility Principle (SRP)

Klasy w projekcie mają przypisane konkretne odpowiedzialności.

- CustomerService odpowiada za operacje związane z klientami.
- EquipmentService odpowiada za operacje związane ze sprzętem.
- RentalService odpowiada za obsługę wypożyczeń.
- StandardRentalPricingStrategy odpowiada za obliczanie standardowego kosztu wypożyczenia.

Dzięki temu zmiana sposobu naliczania ceny nie wymaga modyfikowania całej logiki wypożyczeń.

## 2. Open/Closed Principle (OCP)

Zasada jest zastosowana poprzez interfejs RentalPricingStrategy.
Można dodać nową implementację strategii cenowej bez zmieniania
istniejącej klasy RentalService.

Drugim przykładem jest EquipmentSpecification, która pozwala
tworzyć i łączyć kryteria wyszukiwania sprzętu.

## 3. Liskov Substitution Principle (LSP)

Serwisy korzystają z interfejsów repozytoriów, a nie z ich
konkretnych implementacji.

Implementacje CustomerRepositoryInMemory,
EquipmentRepositoryInMemory i RentalRepositoryInMemory
realizują kontrakty zdefiniowane przez interfejsy domenowe.

Pozwala to zastępować sposób przechowywania danych inną
implementacją, która zachowuje ten sam kontrakt.

## 4. Interface Segregation Principle (ISP)

Projekt posiada oddzielne interfejsy CustomerRepository,
EquipmentRepository i RentalRepository.

Każdy interfejs udostępnia operacje dotyczące konkretnego
rodzaju obiektów. Klasy nie muszą implementować metod,
które nie są związane z ich odpowiedzialnością.

## 5. Dependency Inversion Principle (DIP)

Klasy aplikacyjne zależą od abstrakcji zdefiniowanych
w domenie, np. CustomerRepository, EquipmentRepository,
RentalRepository i RentalPricingStrategy.

Konkretne implementacje repozytoriów znajdują się
w warstwie infrastruktury.

Obiekty są łączone ręcznie w ApplicationConfig,
co pozwala zachować kontrolę nad zależnościami
bez korzystania z frameworka Dependency Injection.
