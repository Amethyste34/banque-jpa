package bo;

import jakarta.persistence.Entity;
import java.io.Serializable;

@Entity
public class Virement extends Operation implements Serializable {
    private static final long serialVersionUID = 1L;

    private String beneficiaire;

    //Constructeur
    public Virement() {
    }

    // Getters & Setters

    public String getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(String beneficiaire) {
        this.beneficiaire = beneficiaire;
    }
}