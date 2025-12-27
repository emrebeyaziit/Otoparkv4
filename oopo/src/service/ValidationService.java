package service;

import exception.InvalidPlateException;
import exception.InvalidInputException;

public class ValidationService {

    public void validatePlate(String plate) throws InvalidPlateException {
        // Reduced length check to 3 for easier testing
        if (plate == null || plate.length() < 3) {
            throw new InvalidPlateException("License plate is too short! Min 3 chars.");
        }
        // Regex check: Only alphanumeric characters and spaces allowed (No special chars)
        if (!plate.matches("[A-Z0-9\\s]+")) {
            throw new InvalidPlateException("License plate allows only letters (A-Z) and numbers!");
        }
    }

    public void validatePhone(String phone) throws InvalidInputException {
        if (phone == null || phone.length() < 10) {
            throw new InvalidInputException("Phone number is too short! (Min 10 digits)");
        }
        // Regex check: Must contain ONLY digits (0-9)
        if (!phone.matches("\\d+")) {
            throw new InvalidInputException("Phone number must contain ONLY digits (0-9)!");
        }
    }
}