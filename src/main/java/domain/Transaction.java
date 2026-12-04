package domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
public class Transaction {
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID transactionId;
    private BigDecimal value;
    private LocalDateTime date;
    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    public Transaction(BigDecimal value, TransactionType transactionType, Account account) {
        valueIsNotNull(value);
        typeIsNotNull(transactionType);
        accountIsNotNull(account);
        validValue(value);
        value = normalizeScale(value);

        this.value = value;
        this.transactionType = transactionType;
        this.date = LocalDateTime.now();
        this.account = account;
    }

    public Transaction() {
    }

    private void validValue(BigDecimal value) {
        BigDecimal MINIMUM_VALUE = new BigDecimal("0.01");
        if (value.compareTo(MINIMUM_VALUE) < 0) {
            throw new IllegalArgumentException("value must be greater than or equal to 0.01");
        }
    }

    private void valueIsNotNull(BigDecimal value) {
        Objects.requireNonNull(value, "The value must not be null.");
    }

    private void typeIsNotNull(TransactionType transactionType) {
        Objects.requireNonNull(transactionType, "The transaction type must not be null.");
    }


    private BigDecimal normalizeScale(BigDecimal value) {
        try {
            return value.setScale(2);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("The value must be adjustable to a scale of 2 without precision loss");
        }
    }

    private void accountIsNotNull(Account account) {
        Objects.requireNonNull(account, "The account must not be null.");
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public void setTransactionId(UUID transactionId) {
        this.transactionId = transactionId;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public BigDecimal getValue() {
        return value;
    }

    public UUID getTransactionId() {
        return transactionId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Account getAccount() {
        return account;
    }
}
