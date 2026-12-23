package domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

public class AccountTest {
    @Test
    public void shouldThrowExceptionWhenUserIsNull() {

        Exception e = Assertions.assertThrows(NullPointerException.class, () -> {
            new Account(null, new String("101010"), new String("101010"), BigDecimal.ZERO);
        });
        Assertions.assertEquals("The user must not be null.", e.getMessage());
    }

    @Test
    public void shouldThrowExceptionWhenAgencyIsNull() {
        Exception e = Assertions.assertThrows(NullPointerException.class, () -> {
            new Account(new User(), null, "101010", BigDecimal.ZERO);
        });
        Assertions.assertEquals("The agency must not be null.", e.getMessage());
    }

    @Test
    public void shouldThrowExceptionWhenBalanceIsNull() {
        Exception e = Assertions.assertThrows(NullPointerException.class, () -> {
            new Account(new User(), "101010", "101010", null);
        });
        Assertions.assertEquals("The balance must not be null.", e.getMessage());
    }

    @Test
    public void shouldThrowExceptionWhenAccountNumberIsNull() {
        Exception e = Assertions.assertThrows(NullPointerException.class, () -> {
            new Account(new User(), "101010", null, BigDecimal.ZERO);
        });
        Assertions.assertEquals("The account number must not be null.", e.getMessage());
    }

    @Test
    public void shouldThrowExceptionWhenInitialBalanceIsNegative() {
        User user = new User("01000081001","10210210");

        Exception e = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Account(user, "10101010", "42023", new BigDecimal("-10.00"));
        });
        Assertions.assertEquals("Initial balance cannot be negative.",e.getMessage());
    }

}
