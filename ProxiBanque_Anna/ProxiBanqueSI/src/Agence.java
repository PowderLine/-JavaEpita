import java.util.ArrayList;

public class Agence {
    private String numero;
    private String dateCreation;
    private Gerant gerant;
    private ArrayList<Conseiller> conseillers = new ArrayList<>();

    public Agence(String numero, String dateCreation, Gerant gerant) {
        if (numero.length() != 5) {
            throw new IllegalArgumentException("Le numero d'agence doit faire 5 caracteres");
        }
        this.numero = numero;
        this.dateCreation = dateCreation;
        this.gerant = gerant;
    }

    public void ajouterConseiller(Conseiller c) {
        conseillers.add(c);
        gerant.getConseillers().add(c);
    }

    public String getNumero() {
        return numero;
    }

    public ArrayList<Conseiller> getConseillers() {
        return conseillers;
    }
}
