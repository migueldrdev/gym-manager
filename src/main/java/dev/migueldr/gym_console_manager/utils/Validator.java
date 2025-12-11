package dev.migueldr.gym_console_manager.utils;

public class Validator {

    public String validateCardNumber(String cardNumber) {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Invalid card number. It must be 16 digits.");
        }
        return cardNumber;
    }

    public String validateNumberDocument(String document) {
        if (document == null || !document.matches("\\d{8,12}")) {
            throw new IllegalArgumentException("Invalid document number. It must be between 9 and 12 digits.");
        }
        return document;
    }

    public String validateExpiryDate(String expiryDate) {
        if (expiryDate == null || !expiryDate.matches("(0[1-9]|1[0-2])/(\\d{2})")) {
            throw new IllegalArgumentException("Invalid expiry date. It must be in MM/YY format.");
        }
        return expiryDate;
    }

    public String validateEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        return email;
    }
}
