package pl.rentit.domain;

public class InvalidDomainDataException extends IllegalArgumentException {

    public InvalidDomainDataException(String message) {
        super(message);
    }
}
