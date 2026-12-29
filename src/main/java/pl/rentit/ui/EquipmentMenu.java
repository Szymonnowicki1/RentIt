package pl.rentit.ui;

import pl.rentit.application.EquipmentService;
import pl.rentit.domain.Equipment;
import pl.rentit.domain.EquipmentCategory;
import pl.rentit.domain.Money;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class EquipmentMenu {

    private final EquipmentService equipmentService;
    private final Scanner scanner;

    public EquipmentMenu(
            EquipmentService equipmentService,
            Scanner scanner) {

        if (equipmentService == null || scanner == null) {
            throw new IllegalArgumentException(
                    "Serwis i scanner są wymagane."
            );
        }

        this.equipmentService = equipmentService;
        this.scanner = scanner;
    }

    public void show() {

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("===== ZARZADZANIE SPRZETEM =====");
            System.out.println("1. Dodaj sprzet");
            System.out.println("2. Wyswietl caly sprzet");
            System.out.println("3. Wyswietl dostepny sprzet");
            System.out.println("4. Usun sprzet");
            System.out.println("5. Powrot do menu glownego");
            System.out.print("Wybierz opcje: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addEquipment();
                case "2" -> showAllEquipment();
                case "3" -> showAvailableEquipment();
                case "4" -> removeEquipment();
                case "5" -> running = false;
                default -> System.out.println(
                        "Nieprawidlowa opcja."
                );
            }
        }
    }

    private void addEquipment() {

        try {
            System.out.print("Podaj nazwe sprzetu: ");
            String name = scanner.nextLine();

            System.out.println("Wybierz kategorie:");
            EquipmentCategory[] categories =
                    EquipmentCategory.values();

            for (int i = 0; i < categories.length; i++) {
                System.out.println(
                        (i + 1) + ". " + categories[i]
                );
            }

            System.out.print("Kategoria: ");
            int categoryChoice =
                    Integer.parseInt(scanner.nextLine());

            if (categoryChoice < 1 ||
                    categoryChoice > categories.length) {
                throw new IllegalArgumentException(
                        "Nieprawidlowa kategoria."
                );
            }

            EquipmentCategory category =
                    categories[categoryChoice - 1];

            System.out.print("Cena za dzien: ");
            Money dailyRate = Money.of(scanner.nextLine());

            Equipment equipment = equipmentService.addEquipment(
                    name,
                    category,
                    dailyRate
            );

            System.out.println("Sprzet zostal dodany!");
            System.out.println("ID: " + equipment.getId());

        } catch (IllegalArgumentException exception) {
            System.out.println(
                    "Blad: " + exception.getMessage()
            );
        }
    }

    private void showAllEquipment() {
        displayEquipment(equipmentService.getAllEquipment());
    }

    private void showAvailableEquipment() {
        displayEquipment(
                equipmentService.getAvailableEquipment()
        );
    }

    private void displayEquipment(List<Equipment> equipmentList) {

        if (equipmentList.isEmpty()) {
            System.out.println("Brak sprzetu do wyswietlenia.");
            return;
        }

        System.out.println("\n===== LISTA SPRZETU =====");

        for (Equipment equipment : equipmentList) {
            System.out.println("-------------------------");
            System.out.println("ID: " + equipment.getId());
            System.out.println("Nazwa: " + equipment.getName());
            System.out.println("Kategoria: " + equipment.getCategory());
            System.out.println(
                    "Cena za dzien: " + equipment.getDailyRate().amount()
            );
            System.out.println("Status: " + equipment.getStatus());
        }
    }

    private void removeEquipment() {

        try {
            System.out.print("Podaj ID sprzetu do usuniecia: ");

            UUID id = UUID.fromString(scanner.nextLine());

            equipmentService.removeEquipment(id);

            System.out.println("Sprzet zostal usuniety.");

        } catch (IllegalArgumentException |
                 IllegalStateException exception) {

            System.out.println(
                    "Blad: " + exception.getMessage()
            );
        }
    }
}
