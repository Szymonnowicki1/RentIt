package pl.rentit.domain;

public class InvalidEquipmentStateException extends IllegalStateException {

    public InvalidEquipmentStateException(String message) {
        super(message);
    }
}
