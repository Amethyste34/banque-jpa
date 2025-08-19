package bo;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Compte implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    private String numero;

    private double solde;

    @ManyToMany(mappedBy = "comptes")
    private Set<Client> clients;

    @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL)
    private Set<Operation> operations;

    {
        operations = new HashSet<>();
    }

    //Constructeur
    public Compte() {}

    public Compte(String numero, Double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    //Méthodes
    public void addOperation(Operation op) {
        operations.add(op);
        op.setCompte(this);
    }

    // Getters & Setters

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public Set<Client> getClients() {
        return clients;
    }

    public void setClients(Set<Client> clients) {
        this.clients = clients;
    }

    public Set<Operation> getOperations() {
        return operations;
    }

    public void setOperations(Set<Operation> operations) {
        this.operations = operations;
    }
}