package util;

import exception.InvalidInputException;

public class ValidationUtil {

    public static void validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty");
        }
    }

    public static void validatePrice(double price) {
        if (price <= 0) {
            throw new InvalidInputException("Price must be greater than 0");
        }
    }

    public static void validateMobile(String mobile) {
        if (mobile.length() != 10) {
            throw new InvalidInputException("Mobile number must be 10 digits");
        }
    }
}