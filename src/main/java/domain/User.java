package domain;

import jakarta.persistence.*;
import org.hibernate.validator.constraints.br.CPF;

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
        this.cpf = normalizeCpf(cpf);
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
