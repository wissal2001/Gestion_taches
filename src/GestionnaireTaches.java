import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GestionnaireTaches {
    private final Path fichier;
    private final List<Tache> taches = new ArrayList<>();

    public GestionnaireTaches(Path fichier) throws IOException {
        this.fichier = fichier;
        if (Files.exists(fichier)) {
            for (String ligne : Files.readAllLines(fichier, StandardCharsets.UTF_8)) {
                taches.add(Tache.depuisLigne(ligne));
            }
        }
    }

    public List<Tache> lister() {
        return List.copyOf(taches);
    }

    public void ajouter(String titre, Priorite priorite) throws IOException {
        taches.add(new Tache(titre, priorite, false));
        sauvegarder();
    }

    public void terminer(int index) throws IOException {
        taches.get(index).terminer();
        sauvegarder();
    }

    public void supprimer(int index) throws IOException {
        taches.remove(index);
        sauvegarder();
    }

    private void sauvegarder() throws IOException {
        Files.write(fichier, taches.stream().map(Tache::versLigne).toList(), StandardCharsets.UTF_8);
    }
}
