import java.util.ArrayList;

public class Gerant {
    private String nom;
    private String prenom;
    private ArrayList<Conseiller> conseillers = new ArrayList<>();

    public Gerant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public ArrayList<Conseiller> getConseillers() {
        return conseillers;
    }
}
