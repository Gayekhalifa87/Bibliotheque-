import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bibliotheque biblio = new Bibliotheque();
        Scanner sc = new Scanner(System.in);

        int choix;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Ajouter un membre");
            System.out.println("2. Ajouter un document");
            System.out.println("3. Emprunter un document");
            System.out.println("4. Rendre un document");
            System.out.println("5. Afficher les emprunts d'un membre");
            System.out.println("6 Afficher tous les membres" );
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine(); // vider le buffer

            switch (choix) {
                case 1:
                    System.out.print("Matricule : ");
                    String mat = sc.nextLine();
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prénom : ");
                    String prenom = sc.nextLine();
                    Membre m = new Membre(mat, nom, prenom, "", "", "");
                    biblio.ajouterMembre(m);
                    break;
                case 2:
                    System.out.print("Titre : ");
                    String titre = sc.nextLine();
                    Document d = new Document("Livre", titre, "Auteur inconnu", LocalDate.now(), true);
                    biblio.ajouterDocument(d);
                    break;
                case 3:
                    System.out.print("Matricule : ");
                    String matEmp = sc.nextLine();
                    System.out.print("Titre du document : ");
                    String titreEmp = sc.nextLine();
                    Membre membreEmp = biblio.trouverMembre(matEmp);
                    Document docEmp = biblio.trouverDocument(titreEmp);
                    if (membreEmp != null && docEmp != null) membreEmp.emprunter(docEmp);
                    else System.out.println("Membre ou document introuvable");
                    break;
                case 4:
                    System.out.print("Matricule : ");
                    String matRen = sc.nextLine();
                    System.out.print("Titre du document : ");
                    String titreRen = sc.nextLine();
                    Membre membreRen = biblio.trouverMembre(matRen);
                    Document docRen = biblio.trouverDocument(titreRen);
                    if (membreRen != null && docRen != null) membreRen.rendre(docRen);
                    else System.out.println("Membre ou document introuvable");
                    break;
                case 5:
                    System.out.print("Matricule : ");
                    String matAff = sc.nextLine();
                    Membre membreAff = biblio.trouverMembre(matAff);
                    if (membreAff != null) membreAff.afficherEmprunts();
                    else System.out.println("Membre introuvable");
                    break;
                case 6:
                    System.out.println("Liste de tous les membres :");
                    biblio.afficherMembres();
                    break;

            }

        } while (choix != 0);

        sc.close();
    }
}
