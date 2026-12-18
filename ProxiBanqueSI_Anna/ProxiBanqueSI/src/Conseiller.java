import java.util.ArrayList;

public class Conseiller {
    private String nom;
    private String prenom;
    private ArrayList<Client> clients = new ArrayList<>();

    public Conseiller(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public ArrayList<Client> getClients() {
        return clients;
    }
}
