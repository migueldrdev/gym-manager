package dev.migueldr.gym_console_manager.utils;

import lombok.RequiredArgsConstructor;

import java.util.InputMismatchException;
import java.util.Scanner;

@RequiredArgsConstructor
public class Io {
    private final Scanner scanner;

    private final Validator validator;

    // Método para imprimir mensajes en consola
    public void print(String message) {
        System.out.println(message);
    }

    public int menu(String title, String... options) {
        print("\n=== " + title + " ===");
        for (int i = 0; i < options.length; i++) {
            print((i + 1) + ". " + options[i]);
        }
        return rangeInt("Select an option", 1, options.length);
    }

    // Método para obtener valores de entrada del usuario con validación
    public String getNotEmptyString(String message) {
        while (true) {
            print(message);
            String entry = scanner.nextLine().trim();
            if(!entry.isEmpty()) {
                return entry;
            }
            print("⚠️ ¡Error! No puedes dejar el campo vacío. Inténtalo de nuevo.");
        }
    }

    public int getInteger(String message) {
        while (true) {
            print(message);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                print("⚠ ¡Error! Please enter a valid number.");
            }
        }
    }

    public double getDouble(String message) {
        while (true) {
            print(message);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (InputMismatchException e) {
                print("⚠ ¡Error! Please enter a valid number decimal.");
            }
        }
    }

    // Métodos específicos para validaciones comunes
    public int rangeInt(String message, int min, int max) {
        while (true) {
            int number = getInteger(message + " (" + min + " - " + max + "): ");
            if (number < min || number > max) {
                print("⚠️ ¡Error! Please enter a number between " + min + " and " + max + ".");
            } else {
                return number;
            }
        }
    }

    public String getValidatedCardNumber(String message) {
        while (true){
            print(message);
            String cardNumber = scanner.nextLine();
            try {
                return validator.validateCardNumber(cardNumber);
            } catch (IllegalArgumentException e) {
                print("⚠️ " + e.getMessage() + "\nPlease try again.");
            }
        }
    }

    public String getValidateNumberDocument(String message) {
        while (true){
            print(message);
            String document = scanner.nextLine();
            try {
                return validator.validateNumberDocument(document);
            } catch (IllegalArgumentException e) {
                print("⚠️ " + e.getMessage() + "\nPlease try again.");
            }
        }
    }

    public String getValidateExpiryDate(String message) {
        while (true){
            print(message);
            String expiryDate = scanner.nextLine();
            try {
                return validator.validateExpiryDate(expiryDate);
            } catch (IllegalArgumentException e) {
                print("⚠️ " + e.getMessage() + "\nPlease try again.");
            }
        }
    }

    public String getValidatedEmail(String message) {
        while (true){
            print(message);
            String email = scanner.nextLine();
            try {
                return validator.validateEmail(email);
            } catch (IllegalArgumentException e) {
                print("⚠️ " + e.getMessage() + "\nPlease try again.");
            }
        }
    }
}
