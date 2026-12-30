package pl.rentit.infrastructure;

import pl.rentit.domain.Identifiable;

public final class EntityValidator {

    private EntityValidator() {
    }

    public static <T extends Identifiable> T requireValid(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException(
                    "Encja nie może być null."
            );
        }

        if (entity.getId() == null) {
            throw new IllegalArgumentException(
                    "Encja musi posiadać identyfikator."
            );
        }

        return entity;
    }
}
