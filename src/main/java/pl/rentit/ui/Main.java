package pl.rentit.ui;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ApplicationConfig config = new ApplicationConfig();

        Scanner scanner = new Scanner(System.in);

        CustomerMenu customerMenu = new CustomerMenu(
                config.getCustomerService(),
                scanner
        );

        EquipmentMenu equipmentMenu = new EquipmentMenu(
                config.getEquipmentService(),
                scanner
        );

        RentalMenu rentalMenu = new RentalMenu(
                config.getRentalService(),
                scanner
        );

        boolean running = true;

        System.out.println("================================");
        System.out.println("          WITAJ W RENTIT");
        System.out.println("    System wypozyczania sprzetu");
        System.out.println("================================");

        while (running) {

            System.out.println();
            System.out.println("1. Zarzadzanie klientami");
            System.out.println("2. Zarzadzanie sprzetem");
            System.out.println("3. Wypozyczenia");
            System.out.println("4. Wyjscie");
            System.out.print("Wybierz opcje: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> customerMenu.show();

                case "2" -> equipmentMenu.show();

                case "3" -> rentalMenu.show();

                case "4" -> {
                    running = false;
                    System.out.println(
                            "Dziekujemy za korzystanie z RentIt!"
                    );
                }

                default -> System.out.println(
                        "Nieprawidlowa opcja. Sprobuj ponownie."
                );
            }
        }

        scanner.close();
    }
}
