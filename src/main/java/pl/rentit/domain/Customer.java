package pl.rentit.domain;

import java.util.UUID;

public class Customer implements Identifiable {

    private final UUID id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private boolean active;

    public Customer(String firstName, String lastName, String email) {
        this.id = UUID.randomUUID();
        this.firstName = validateName(firstName, "Imię");
        this.lastName = validateName(lastName, "Nazwisko");
        this.email = validateEmail(email);
        this.active = true;
    }

    private String validateName(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new InvalidDomainDataException(
                    fieldName + " nie może być puste."
            );
        }

        return value.trim();
    }

    private String validateEmail(String email) {
        if (email == null || !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new InvalidDomainDataException(
                    "Podany adres e-mail jest nieprawidłowy."
            );
        }

        return email.trim().toLowerCase();
    }

    public void deactivate() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

    public boolean isActive() {
        return active;
    }

    public UUID getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }
}
