import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
    private List<Membre> membres;
    private List<Document> documents;

    public Bibliotheque() {
        membres = new ArrayList<>();
        documents = new ArrayList<>();
    }

    public void ajouterMembre(Membre m) {
        membres.add(m);
        System.out.println("Membre ajouté : " + m.getNom());
    }

    public void ajouterDocument(Document d) {
        documents.add(d);
        System.out.println("Document ajouté : " + d.getTitre());
    }

    public Membre trouverMembre(String matricule) {
        for (Membre m : membres) {
            if (m.getMatricule().equals(matricule)) return m;
        }
        return null;
    }

    public Document trouverDocument(String titre) {
        for (Document d : documents) {
            if (d.getTitre().equals(titre)) return d;
        }
        return null;
    }
    // Retourner tous les membres
    public List<Membre> getMembres() {
        return membres;
    }
    public void afficherMembres() {
        if (membres.isEmpty()) {  // vérifie si la liste est vide
            System.out.println("Aucun membre dans la bibliothèque.");
        } else {
            System.out.println("Liste des membres :");
            for (Membre m : membres) {
                System.out.println("- " + m.getMatricule() + " : " + m.getNom() + " " + m.getPrenom());
            }
        }
    }
}
