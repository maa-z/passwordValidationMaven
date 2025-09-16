package org.example.exceptions;

public class PasswordLowerCaseMissingException extends Exception {
    public PasswordLowerCaseMissingException(String message) {
        super(message);
    }
}
