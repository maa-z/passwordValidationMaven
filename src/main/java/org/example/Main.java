package org.example;

import org.example.data.PasswordData;
import org.example.validator.PasswordValidator;


public class Main {
    public static void main(String[] args) {
        PasswordValidator validator = new PasswordValidator();

        try {
            PasswordData password = new PasswordData("TESTPASS23");
            boolean result = validator.isPasswordValid(password);
            System.out.println("Password validation result: " + result);
        } catch (Exception e) {
            System.err.println("Validation failed: " + e.getMessage());
        }
    }
}