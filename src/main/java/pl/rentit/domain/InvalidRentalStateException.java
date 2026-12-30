package pl.rentit.domain;

public class InvalidRentalStateException extends IllegalStateException {

    public InvalidRentalStateException(String message) {
        super(message);
    }
}
