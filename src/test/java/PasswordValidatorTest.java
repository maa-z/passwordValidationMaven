import org.junit.jupiter.api.Test;
import org.example.data.PasswordData;
import org.example.validator.PasswordValidator;

import org.example.exceptions.PasswordNullException;
import org.example.exceptions.PasswordTooShortException;
import org.example.exceptions.PasswordNumberMissingException;
import org.example.exceptions.PasswordLowerCaseMissingException;
import org.example.exceptions.PasswordUpperCaseMissingException;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {

    @Test
    void testValidPassword() throws Exception {
        PasswordValidator validator = new PasswordValidator();
        assertTrue(validator.isPasswordValid(new PasswordData("GoodPass123")));
    }

    @Test
    void testShortPassword() {
        PasswordValidator validator = new PasswordValidator();
        assertThrows(PasswordTooShortException.class, () -> {
            validator.isPasswordValid(new PasswordData("Short1"));
        });
    }

    @Test
    void testNullPassword() {
        PasswordValidator validator = new PasswordValidator();
        assertThrows(PasswordNullException.class, () -> {
            validator.isPasswordValid(new PasswordData(null));
        });
    }

    @Test
    void testMissingUpperPassword() {
        PasswordValidator validator = new PasswordValidator();
        assertThrows(PasswordUpperCaseMissingException.class, () -> {
            validator.isPasswordValid(new PasswordData("hellowordone"));
        });
    }

    @Test
    void testMissingUpperPassword2() {
        PasswordValidator validator = new PasswordValidator();
        assertThrows(PasswordUpperCaseMissingException.class, () -> {
            validator.isPasswordValid(new PasswordData("123456789"));
        });
    }

    @Test
    void testMissingLowerPassword() {
        PasswordValidator validator = new PasswordValidator();
        assertThrows(PasswordLowerCaseMissingException.class, () -> {
            validator.isPasswordValid(new PasswordData("HELLOWORLDONE"));
        });
    }

    @Test
    void testValidPassword2() throws Exception {
        PasswordValidator validator = new PasswordValidator();
        assertTrue(validator.isPasswordValid(new PasswordData("lowercase123")));
    }
}
