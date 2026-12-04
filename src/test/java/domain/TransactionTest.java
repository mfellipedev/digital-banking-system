package domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class TransactionTest {

    @Test
    void shouldThrowExceptionWhenValueIsBelowOneCent() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Transaction(new BigDecimal("0.00"), TransactionType.CREDIT, new Account());
        });
    }

    @Test
    void shouldNotThrowExceptionWhenValueIsOneCent() {
        Assertions.assertDoesNotThrow(() -> {
            new Transaction(new BigDecimal("0.01"), TransactionType.CREDIT, new Account());
        });
    }

    @Test
    void shouldThrowExecutionWhenScaleIsGreaterThanTwo() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Transaction(new BigDecimal("100.005"), TransactionType.CREDIT, new Account());
        });
    }

    @Test
    void shouldNormalizeValueToScale2WhenExtraDigitsAreZeros() {
        Transaction transaction = new Transaction(new BigDecimal("100.500"), TransactionType.CREDIT, new Account());
        Assertions.assertEquals(new BigDecimal("100.50"), transaction.getValue());
    }

    @Test
    void shouldThrowNullPointerWhenValueIsNull() {

        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            new Transaction(null, TransactionType.CREDIT, new Account());
        });
        Assertions.assertEquals("The value must not be null.", exception.getMessage());

    }
    @Test
    void shouldThrowNullPointerWhenAccountIsNull() {
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            new Transaction(new BigDecimal("100.00"), TransactionType.CREDIT, null);
        });
        Assertions.assertEquals("The account must not be null.", exception.getMessage());
    }

    @Test
    void shouldThrowNullPointerWhenTransactionTypeIsNull() {
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> {
            new Transaction(new BigDecimal("100.00"), (TransactionType) null, new Account());      });
        Assertions.assertEquals("The transaction type must not be null.", exception.getMessage());
    }
}
