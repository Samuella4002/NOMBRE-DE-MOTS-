//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Chemin vers le fichier qui se trouve à l'intérieur du dossier src
        String chemin = "src/texte.txt";
        File fichier = new File(chemin);

        int compteurTotal = 0;

        try {
            // Création du scanner pour lire le fichier
            Scanner lecteur = new Scanner(fichier);

            // Boucle : tant qu'il y a une ligne à lire
            while (lecteur.hasNextLine()) {
                String ligne = lecteur.nextLine();

                // Séparation de la ligne par les espaces pour obtenir un tableau de mots
                String[] mots = ligne.split(" ");


                if (!ligne.trim().isEmpty()) {
                    compteurTotal = compteurTotal + mots.length;
                }
            }

            // On ferme le lecteur et on affiche le résultat
            lecteur.close();
            System.out.println("Nombre de mots trouvés : " + compteurTotal);

        } catch (Exception e) {
            // Si le fichier n'est pas trouvé dans src/
            System.out.println("Erreur : Vérifiez que le fichier texte.txt est bien dans le dossier src");
        }
    }
}