//package org.example.validator;
//
//import org.example.config.AppConfig;
//import org.example.data.PasswordData;
//import org.example.exceptions.*;
//
//public class PasswordValidator {
//
//    public boolean isPasswordValid(PasswordData passwordData) throws Exception {
//        String password = passwordData.getPassword();
//
//        if (password == null) {
//            throw new PasswordNullException("Password cannot be null.");
//        }
//
//        int conditionsPassed = 1;
//
//        // Rule 1: Length check (mandatory)
//        if (password.length() < AppConfig.MIN_PASSWORD_LENGTH) {
//            throw new PasswordTooShortException("Password must be at least " + AppConfig.MIN_PASSWORD_LENGTH + " characters long.");
//        }
//
//        // Rule 2: Uppercase
//        if (password.chars().anyMatch(Character::isUpperCase)) {
//            conditionsPassed++;
//        } else {
//            throw new PasswordUpperCaseMissingException("Password must contain at least one uppercase letter.");
//        }
//
//        // Rule 3: Lowercase
//        if (password.chars().anyMatch(Character::isLowerCase)) {
//            conditionsPassed++;
//        } else {
//            throw new PasswordLowerCaseMissingException("Password must contain at least one lowercase letter.");
//        }
//
//        // Rule 4: Digit
//        if (password.chars().anyMatch(Character::isDigit)) {
//            conditionsPassed++;
//        } else {
//            throw new PasswordNumberMissingException("Password must contain at least one number.");
//        }
//
//        // Rule 5: At least 3 conditions must be true
//        return conditionsPassed >= AppConfig.REQUIRED_CONDITIONS;
//    }
//}




















package org.example.validator;

import org.example.config.AppConfig;
import org.example.data.PasswordData;
import org.example.exceptions.*;

import java.util.ArrayList;
import java.util.List;

public class PasswordValidator {

    public boolean isPasswordValid(PasswordData passwordData) throws Exception {
        String password = passwordData.getPassword();

        if (password == null) {
            throw new PasswordNullException("Password cannot be null.");
        }

        // Rule 1: Length check (mandatory)
        if (password.length() < AppConfig.MIN_PASSWORD_LENGTH) {
            throw new PasswordTooShortException(
                    "Password must be at least " + AppConfig.MIN_PASSWORD_LENGTH + " characters long."
            );
        }

        int conditionsPassed = 1;
        List<Exception> failures = new ArrayList<>();

        // Rule 2: Uppercase
        if (password.chars().anyMatch(Character::isUpperCase)) {
            conditionsPassed++;
        } else {
            failures.add(new PasswordUpperCaseMissingException("Password must contain at least one uppercase letter."));
        }

        // Rule 3: Lowercase
        if (password.chars().anyMatch(Character::isLowerCase)) {
            conditionsPassed++;
        } else {
            failures.add(new PasswordLowerCaseMissingException("Password must contain at least one lowercase letter."));
        }

        // Rule 4: Digit
        if (password.chars().anyMatch(Character::isDigit)) {
            conditionsPassed++;
        } else {
            failures.add(new PasswordNumberMissingException("Password must contain at least one number."));
        }

        // Rule 5: At least 3 conditions must be true
        if (conditionsPassed >= AppConfig.REQUIRED_CONDITIONS) {
            return true;
        } else {
            // If less than 3 → throw first failure (or combine messages)
            throw failures.isEmpty() ?
                    new Exception("Password failed validation.") : failures.get(0);
        }
    }
}
