package app;

import bo.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class AppBanque {

    public static void main(String[] args) {



        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("banque-jpa");
             EntityManager em = emf.createEntityManager();) {
            em.getTransaction().begin();

            // ---- CREATE ----
            Adresse adresse = new Adresse(10, "rue Victor Hugo", "75000", "Paris");
            Client client = new Client("Dupont", "Jean", adresse);

            Compte compte1 = new Compte("FR123456", 1000.0);
            Compte compte2 = new Compte("FR987654", 2000.0);

            Operation op1 = new Operation(LocalDateTime.now(), 100.0, "Versement salaire");
            Operation op2 = new Operation(LocalDateTime.now(), -50.0, "Paiement courses");

            compte1.getOperations().add(op1);
            compte1.getOperations().add(op2);

            // Lier le client et ses comptes
            Set<Compte> comptes = new HashSet<>();
            comptes.add(compte1);
            comptes.add(compte2);
            client.setComptes(comptes);

            Banque banque = new Banque("Banque Populaire");
            banque.getClients().add(client);

            // Cascade fait que tout sera persistant via banque
            em.persist(banque);

            em.getTransaction().commit();

            // ---- READ ----
            Banque b = em.find(Banque.class, banque.getId());
            System.out.println("Banque trouvée : " + b.getNom());
            for (Client c : b.getClients()) {
                System.out.println("Client : " + c.getNom() + " " + c.getPrenom());
                for (Compte cp : c.getComptes()) {
                    System.out.println("  Compte : " + cp.getNumero() + " - Solde: " + cp.getSolde());
                }
            }

            // ---- UPDATE ----
            em.getTransaction().begin();
            compte1.setSolde(compte1.getSolde() + 500.0); // Ajout argent
            em.merge(compte1);
            em.getTransaction().commit();
            System.out.println("Nouveau solde du compte " + compte1.getNumero() + " : " + compte1.getSolde());

            // ---- DELETE ----
            em.getTransaction().begin();
            Operation opToDelete = em.find(Operation.class, op2.getId());
            if (opToDelete != null) {
                em.remove(opToDelete);
                System.out.println("Opération supprimée : " + opToDelete.getMotif());
            }
            em.getTransaction().commit();

        }
    }
}