package pl.rentit.ui;

import pl.rentit.application.CustomerService;
import pl.rentit.domain.Customer;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class CustomerMenu {

    private final CustomerService customerService;
    private final Scanner scanner;

    public CustomerMenu(
            CustomerService customerService,
            Scanner scanner) {

        if (customerService == null || scanner == null) {
            throw new IllegalArgumentException(
                    "Serwis i scanner są wymagane."
            );
        }

        this.customerService = customerService;
        this.scanner = scanner;
    }

    public void show() {

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("===== ZARZADZANIE KLIENTAMI =====");
            System.out.println("1. Zarejestruj klienta");
            System.out.println("2. Wyswietl wszystkich klientow");
            System.out.println("3. Wyszukaj klienta po ID");
            System.out.println("4. Powrot do menu glownego");
            System.out.print("Wybierz opcje: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> registerCustomer();
                case "2" -> showAllCustomers();
                case "3" -> findCustomer();
                case "4" -> running = false;
                default -> System.out.println(
                        "Nieprawidlowa opcja."
                );
            }
        }
    }

    private void registerCustomer() {

        try {
            System.out.print("Podaj imie: ");
            String firstName = scanner.nextLine();

            System.out.print("Podaj nazwisko: ");
            String lastName = scanner.nextLine();

            System.out.print("Podaj e-mail: ");
            String email = scanner.nextLine();

            Customer customer = customerService.registerCustomer(
                    firstName,
                    lastName,
                    email
            );

            System.out.println("Klient zostal zarejestrowany!");
            System.out.println("ID: " + customer.getId());

        } catch (IllegalArgumentException |
                 IllegalStateException exception) {

            System.out.println("Blad: " + exception.getMessage());
        }
    }

    private void showAllCustomers() {

        List<Customer> customers =
                customerService.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("Brak zarejestrowanych klientow.");
            return;
        }

        System.out.println("\n===== LISTA KLIENTOW =====");

        for (Customer customer : customers) {
            System.out.println("-------------------------");
            System.out.println("ID: " + customer.getId());
            System.out.println("Imie: " + customer.getFirstName());
            System.out.println("Nazwisko: " + customer.getLastName());
            System.out.println("E-mail: " + customer.getEmail());
            System.out.println(
                    "Status: " +
                            (customer.isActive() ? "Aktywny" : "Nieaktywny")
            );
        }
    }

    private void findCustomer() {

        try {
            System.out.print("Podaj ID klienta: ");
            UUID id = UUID.fromString(scanner.nextLine());

            Customer customer = customerService.findCustomer(id);

            System.out.println("\nZnaleziono klienta:");
            System.out.println("Imie: " + customer.getFirstName());
            System.out.println("Nazwisko: " + customer.getLastName());
            System.out.println("E-mail: " + customer.getEmail());

        } catch (IllegalArgumentException exception) {
            System.out.println(
                    "Nieprawidlowe ID lub nie znaleziono klienta."
            );
        }
    }
}
