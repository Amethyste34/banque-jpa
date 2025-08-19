package bo;

import jakarta.persistence.Entity;
import java.io.Serializable;

@Entity
public class LivretA extends Compte implements Serializable {
    private static final long serialVersionUID = 1L;

    private double taux;

    //Constructeur
    public LivretA() {}

    // Getters & Setters

    public double getTaux() {
        return taux;
    }

    public void setTaux(double taux) {
        this.taux = taux;
    }
}