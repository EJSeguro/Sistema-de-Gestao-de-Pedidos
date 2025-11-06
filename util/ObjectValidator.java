package util;

public class ObjectValidator {
    public static void validateRequired(Object field, String fieldName) {
        if (field == null) {
            throw new ValidationException("O campo '" + fieldName + "' não pode ser nulo.");
        }
        if (field instanceof String && ((String) field).isBlank()) {
            throw new ValidationException("O campo '" + fieldName + "' não pode estar em branco.");
        }
        if (field instanceof Number && ((Number) field).doubleValue() <= 0) {
            throw new ValidationException("O campo '" + fieldName + "' deve ser maior que zero.");
        }
    }
}