import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner clavier = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        GestionnaireTaches gestionnaire = new GestionnaireTaches(Path.of("taches.txt"));
        while (true) {
            System.out.println("\n1. Lister  2. Ajouter  3. Terminer  4. Supprimer  0. Quitter");
            switch (demander("Choix : ")) {
                case "1" -> afficher(gestionnaire.lister());
                case "2" -> ajouter(gestionnaire);
                case "3" -> {
                    int i = choisir(gestionnaire.lister());
                    if (i >= 0) gestionnaire.terminer(i);
                }
                case "4" -> {
                    int i = choisir(gestionnaire.lister());
                    if (i >= 0) gestionnaire.supprimer(i);
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private static String demander(String message) {
        System.out.print(message);
        return clavier.nextLine().trim();
    }

    private static void afficher(List<Tache> taches) {
        if (taches.isEmpty()) System.out.println("Aucune tâche.");
        for (int i = 0; i < taches.size(); i++) {
            System.out.println((i + 1) + ". " + taches.get(i));
        }
    }

    private static void ajouter(GestionnaireTaches gestionnaire) throws IOException {
        String titre = demander("Titre : ");
        if (titre.isEmpty()) {
            System.out.println("Titre vide, tâche ignorée.");
            return;
        }
        Priorite priorite = switch (demander("Priorité (1 basse, 2 moyenne, 3 haute) : ")) {
            case "1" -> Priorite.BASSE;
            case "3" -> Priorite.HAUTE;
            default -> Priorite.MOYENNE;
        };
        gestionnaire.ajouter(titre, priorite);
    }

    private static int choisir(List<Tache> taches) {
        afficher(taches);
        if (taches.isEmpty()) return -1;
        try {
            int n = Integer.parseInt(demander("Numéro : "));
            if (n >= 1 && n <= taches.size()) return n - 1;
        } catch (NumberFormatException e) {
            // message commun ci-dessous
        }
        System.out.println("Numéro invalide.");
        return -1;
    }
}
