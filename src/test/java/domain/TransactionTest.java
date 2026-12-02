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
}
