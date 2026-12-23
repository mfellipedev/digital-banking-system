package domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;


@Entity
public class Account {
    @OneToOne
    private User user;
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String agency;
    private String accountNumber;
    BigDecimal balance;

    public Account(User user, String agency, String accountNumber, BigDecimal balance) {
        this.user = Objects.requireNonNull(user, "The user must not be null.");
        this.agency = Objects.requireNonNull(agency, "The agency must not be null.");
        this.accountNumber = Objects.requireNonNull(accountNumber, "The account number must not be null.");
        this.balance = Objects.requireNonNull(balance, "The balance must not be null.");

        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
    }
    public Account() {}

    public User getUser() {
        return user;
    }

    public UUID getId() {
        return id;
    }

    public String getAgency() {
        return agency;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
