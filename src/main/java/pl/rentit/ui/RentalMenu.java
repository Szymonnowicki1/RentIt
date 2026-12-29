package pl.rentit.ui;

import pl.rentit.application.RentalService;
import pl.rentit.domain.Rental;
import pl.rentit.domain.RentalPeriod;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class RentalMenu {

    private final RentalService rentalService;
    private final Scanner scanner;

    public RentalMenu(
            RentalService rentalService,
            Scanner scanner) {

        if (rentalService == null || scanner == null) {
            throw new IllegalArgumentException(
                    "Serwis i scanner są wymagane."
            );
        }

        this.rentalService = rentalService;
        this.scanner = scanner;
    }

    public void show() {

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("===== WYPOZYCZENIA =====");
            System.out.println("1. Wypozycz sprzet");
            System.out.println("2. Wyswietl wszystkie wypozyczenia");
            System.out.println("3. Wyswietl aktywne wypozyczenia");
            System.out.println("4. Zwroc sprzet");
            System.out.println("5. Anuluj wypozyczenie");
            System.out.println("6. Historia wypozyczen klienta");
            System.out.println("7. Powrot do menu glownego");
            System.out.print("Wybierz opcje: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> rentEquipment();
                case "2" -> showAllRentals();
                case "3" -> showActiveRentals();
                case "4" -> returnEquipment();
                case "5" -> cancelRental();
                case "6" -> showCustomerHistory();
                case "7" -> running = false;
                default -> System.out.println(
                        "Nieprawidlowa opcja."
                );
            }
        }
    }

    private void rentEquipment() {

        try {
            System.out.print("Podaj ID klienta: ");
            UUID customerId = UUID.fromString(scanner.nextLine());

            System.out.print("Podaj ID sprzetu: ");
            UUID equipmentId = UUID.fromString(scanner.nextLine());

            System.out.print("Data rozpoczecia (RRRR-MM-DD): ");
            LocalDate startDate =
                    LocalDate.parse(scanner.nextLine());

            System.out.print("Data zakonczenia (RRRR-MM-DD): ");
            LocalDate endDate =
                    LocalDate.parse(scanner.nextLine());

            RentalPeriod period = new RentalPeriod(
                    startDate,
                    endDate
            );

            Rental rental = rentalService.rentEquipment(
                    customerId,
                    equipmentId,
                    period
            );

            System.out.println("Sprzet zostal wypozyczony!");
            System.out.println("ID wypozyczenia: " + rental.getId());
            System.out.println("Koszt: " + rental.getTotalCost().amount());

        } catch (IllegalArgumentException |
                 IllegalStateException exception) {

            System.out.println(
                    "Blad: " + exception.getMessage()
            );
        }
    }

    private void showAllRentals() {
        displayRentals(rentalService.getAllRentals());
    }

    private void showActiveRentals() {
        displayRentals(rentalService.getActiveRentals());
    }

    private void displayRentals(List<Rental> rentals) {

        if (rentals.isEmpty()) {
            System.out.println("Brak wypozyczen.");
            return;
        }

        for (Rental rental : rentals) {
            System.out.println("-------------------------");
            System.out.println("ID: " + rental.getId());
            System.out.println(
                    "Klient: " +
                            rental.getCustomer().getFirstName() + " " +
                            rental.getCustomer().getLastName()
            );
            System.out.println(
                    "Sprzet: " + rental.getEquipment().getName()
            );
            System.out.println(
                    "Okres: " + rental.getPeriod().startDate() +
                            " - " + rental.getPeriod().endDate()
            );
            System.out.println(
                    "Koszt: " + rental.getTotalCost().amount()
            );
            System.out.println("Status: " + rental.getStatus());
        }
    }

    private void returnEquipment() {

        try {
            System.out.print("Podaj ID wypozyczenia: ");
            UUID rentalId = UUID.fromString(scanner.nextLine());

            System.out.print("Data zwrotu (RRRR-MM-DD): ");
            LocalDate returnDate =
                    LocalDate.parse(scanner.nextLine());

            rentalService.returnEquipment(rentalId, returnDate);

            System.out.println("Sprzet zostal zwrocony.");

        } catch (IllegalArgumentException |
                 IllegalStateException exception) {

            System.out.println(
                    "Blad: " + exception.getMessage()
            );
        }
    }

    private void cancelRental() {

        try {
            System.out.print("Podaj ID wypozyczenia: ");
            UUID rentalId = UUID.fromString(scanner.nextLine());

            rentalService.cancelRental(rentalId);

            System.out.println("Wypozyczenie zostalo anulowane.");

        } catch (IllegalArgumentException |
                 IllegalStateException exception) {

            System.out.println(
                    "Blad: " + exception.getMessage()
            );
        }
    }

    private void showCustomerHistory() {

        try {
            System.out.print("Podaj ID klienta: ");
            UUID customerId = UUID.fromString(scanner.nextLine());

            displayRentals(
                    rentalService.getCustomerRentalHistory(customerId)
            );

        } catch (IllegalArgumentException exception) {
            System.out.println(
                    "Blad: " + exception.getMessage()
            );
        }
    }
}
