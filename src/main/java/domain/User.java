package domain;

import ch.qos.logback.core.joran.conditional.IfAction;
import jakarta.persistence.*;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.hibernate.validator.constraints.br.CPF;

import java.util.Objects;
import java.util.UUID;

@Entity
public class User {
    /**
     * Unique identifier for the user.
     * Uses UUID to prevent IDOR (Insecure Direct Object Reference) enumeration attacks
     * and ensure greater security when exposing routes and data.
     */
    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
private UUID id;
    @CPF
    @Column(unique = true)
    private String cpf;
    private String passwordHash;

    public User(){}
    public User(String cpf, String passwordHash){
        Objects.requireNonNull(cpf,"CPF must not be null.");
        Objects.requireNonNull(passwordHash,"passwordHash must not be null.");
        this.cpf = normalizeCpf(cpf);
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        if(!validator.validate(this).isEmpty()){
            throw new IllegalArgumentException("CPF invalid.");
        }
        this.passwordHash = passwordHash;
    }

    public String getCpf() {
        return cpf;
    }

    private String normalizeCpf(String cpf) {
        cpf = cpf.trim();
        return cpf.replace("-","").replace(".","").replace(",","").replace(" ","");

    }


}
