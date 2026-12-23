public class Tache {
    private final String titre;
    private final Priorite priorite;
    private boolean terminee;

    public Tache(String titre, Priorite priorite, boolean terminee) {
        this.titre = titre;
        this.priorite = priorite;
        this.terminee = terminee;
    }

    public void terminer() {
        terminee = true;
    }

    public String versLigne() {
        return terminee + ";" + priorite + ";" + titre;
    }

    public static Tache depuisLigne(String ligne) {
        String[] p = ligne.split(";", 3);
        return new Tache(p[2], Priorite.valueOf(p[1]), Boolean.parseBoolean(p[0]));
    }

    @Override
    public String toString() {
        return (terminee ? "[x] " : "[ ] ") + titre + " (" + priorite + ")";
    }
}
