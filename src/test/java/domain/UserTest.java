package domain;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

public class UserTest {
    static ValidatorFactory factory;
    static Validator validator;

    @BeforeAll
    public static void setUpClass() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    public static void tearDownClass() {
        factory.close();
    }

    @Test
    public void shouldValidateFormatWithDash() {
        String cpf = "010.000.810-01";
        String passwordHash = "password";
        User user = new User(cpf, passwordHash);

        Set<ConstraintViolation<User>> constraintViolationsOne = validator.validate(user);
        Assertions.assertTrue(constraintViolationsOne.isEmpty());
    }

    @Test
    public void shouldValidateFormatWithoutDash() {
        String cpf = "01000081001";
        String passwordHash = "password";
        User user = new User(cpf, passwordHash);

        Set<ConstraintViolation<User>> constraintViolationsTwo = validator.validate(user);
        Assertions.assertTrue(constraintViolationsTwo.isEmpty());
    }

    @Test
    void shouldHaveViolations() {
        String cpf = "01000081002";
        String passwordHash = "password";
        User user = new User(cpf, passwordHash);
        Set<ConstraintViolation<User>> constraintViolations = validator.validate(user);
        boolean hasCpfViolation = constraintViolations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("cpf"));
        Assertions.assertTrue(hasCpfViolation);
    }

    @Test
    public void shouldNormalizeCpfToContainOnlyNumbers() {
        String cpf = "010.000.810-01";
        String cpfExpected = "01000081001";
        String passwordHash = "password";

        User user = new User(cpf, passwordHash);
        Assertions.assertEquals(cpfExpected, user.getCpf());
    }

    @Test
    public void shouldRecuseCpfWithSpaces() {
        String cpf = "010 000 810 01";
        String cpfFormated = "01000081001";
        String passwordHash = "password";
        User user = new User(cpf, passwordHash);
        Assertions.assertEquals(cpfFormated, user.getCpf());
    }

    @Test
    public void shouldThrowExceptionWhenCpfIsNull() {
        String cpf = null;
        String passwordHash = "password";
        Exception exception = Assertions.assertThrows(NullPointerException.class, () -> {
            new User(cpf, passwordHash);
        });
        Assertions.assertEquals("CPF must not be null.",exception.getMessage());
    }

    @Test
    public void shouldThrowExceptionWhenPasswordHashIsNull() {
        String cpf = "01000081001";
        String passwordHash = null;
        Exception exception = Assertions.assertThrows(NullPointerException.class, () -> {
            new User(cpf, passwordHash);
        });
        Assertions.assertEquals("passwordHash must not be null.",exception.getMessage());
    }

    @Test
    public void shouldThrowExceptionWhenCpfIsInvalid(){
        String cpf = "11111111111";
        String passwordHash = "password";
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new User(cpf, passwordHash);
        });
        Assertions.assertFalse(exception.getMessage().contains(cpf));
    }
}