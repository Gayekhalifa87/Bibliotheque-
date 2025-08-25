import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Document {
    private String type;
    private String titre;
    private String auteur;
    private LocalDate dateEdition;
    private boolean disponible;

    public Document(String type, String titre, String auteur, LocalDate dateEdition, boolean disponible) {
        this.type = type;
        this.titre = titre;
        this.auteur = auteur;
        this.dateEdition = dateEdition;
        this.disponible = disponible;
    }

    public String getType() {
        return type;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    //mettre le bon format pour la date
    public LocalDate getDateEdition() {
        return dateEdition;
    }
    //mettre dispo par defaut
    public boolean isDisponible() {
        return disponible;
    }
    //modifier la disponibilte
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Méthode pour emprunter le document
    public void emprunter() {
        if(disponible) {   // si le document est disponible
            disponible = false;  // on le marque comme emprunté
            System.out.println(titre + " a été emprunté.");
        } else {
            System.out.println(titre + " n'est pas disponible pour le moment.");
        }
    }
    // Méthode pour rendre le document
    public void rendre() {
        if(!disponible) {  // si le document est actuellement emprunté
            disponible = true;   // on le rend disponible
            System.out.println(titre + " a été rendu.");
        } else {
            System.out.println(titre + " le document a déjà ete rendu.");
        }
    }

}