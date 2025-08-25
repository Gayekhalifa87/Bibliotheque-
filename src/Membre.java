import java.util.ArrayList;
import java.util.List;

public class Membre {
    private String matricule;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String adresse;
    private List<Document> emprunts;


    public Membre(String matricule, String nom, String prenom, String email, String telephone, String adressee) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.adresse = adressee;
        this.emprunts =new ArrayList<>();
    }

    //les getters
    public String getMatricule(){
        return matricule;
    }
    public String getNom() {
        return nom;
    }
    public String  getPrenom (){
        return prenom;
    }
    public  String getEmail(){
        return email;
    }
    public  String getTelephone(){
        return telephone;
    }
    public String getAdresse(){
        return adresse;
    }
    public List<Document> getEmprunts(){
        return emprunts;
    }

//emprunter un  document
    public void emprunter(Document doc) {
        if (!doc.isDisponible()) {
            System.out.println(doc.getTitre() + " n'est pas disponible.");
            return;
        }
        doc.setDisponible(false);
        emprunts.add(doc);
        System.out.println(nom + " a emprunté " + doc.getTitre());
    }

    public void rendre(Document doc) {
        if (emprunts.contains(doc)) {
            doc.setDisponible(true);
            emprunts.remove(doc);
            System.out.println(nom + " a rendu le document : " + doc.getTitre());
        } else {
            System.out.println(nom + " n'a pas emprunté ce document.");
        }
    }
    // ✅ Méthode pour afficher les emprunts
    public void afficherEmprunts() {
        if (emprunts.isEmpty()) {
            System.out.println(nom + " " + prenom + " n'a aucun emprunt.");
        } else {
            System.out.println("Documents empruntés par " + nom + " " + prenom + " :");
            for (Document doc : emprunts) {
                System.out.println("- " + doc.getTitre() + " (" + doc.getType() + ")");
            }
        }
    }
}
