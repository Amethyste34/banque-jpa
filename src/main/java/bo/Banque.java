package bo;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Banque implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    @OneToMany(mappedBy = "banque", cascade =  CascadeType.ALL)
    private Set<Client> clients;

    {
        clients = new HashSet<>();
    }

    {
        System.out.println("un constructeur est appelé");
    }

    static {
        System.out.println("chargement de la classe");
    }

    //Constructeurs
    public Banque () {}

    public Banque(String nom) { this.nom = nom; }

    //Méthodes
    public void addClient(Client client) {
        clients.add(client);
        client.setBanque(this);
    }

    // Getters & Setters

    public Integer getId() {
        return id;
    }

    public Set<Client> getClients() {
        return clients;
    }

    public String getNom() {
        return nom;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setClients(Set<Client> clients) {
        this.clients = clients;
    }
}