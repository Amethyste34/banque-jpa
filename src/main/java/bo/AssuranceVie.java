package bo;

import jakarta.persistence.Entity;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
public class AssuranceVie extends Compte implements Serializable {
    private static final long serialVersionUID = 1L;

    private LocalDate dateFin;
    private double taux;

    //Constructeur
    public AssuranceVie() {}

    // Getters & Setters

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public double getTaux() {
        return taux;
    }

    public void setTaux(double taux) {
        this.taux = taux;
    }
}