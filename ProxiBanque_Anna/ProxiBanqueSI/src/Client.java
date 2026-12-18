public class Client {
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private boolean entreprise;
    private CompteCourant compteCourant;
    private CompteEpargne compteEpargne;
    private CarteBancaire carte;

    public Client(String nom, String prenom, String adresse, String codePostal, String ville, String telephone, boolean entreprise) {
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.codePostal = codePostal;
        this.ville = ville;
        this.telephone = telephone;
        this.entreprise = entreprise;
    }

    public double totalComptes() {
        double total = 0;
        if (compteCourant != null) total += compteCourant.getSolde();
        if (compteEpargne != null) total += compteEpargne.getSolde();
        return total;
    }

    public void afficher() {
        System.out.println(prenom + " " + nom + ", " + adresse + " " + codePostal + " " + ville + ", " + telephone);
    }

    public String getNom() { return nom; }
    public boolean isEntreprise() { return entreprise; }
    public CompteCourant getCompteCourant() { return compteCourant; }
    public CompteEpargne getCompteEpargne() { return compteEpargne; }
    public CarteBancaire getCarte() { return carte; }

    public void setAdresse(String adresse) { this.adresse = adresse; }
    public void setCodePostal(String codePostal) { this.codePostal = codePostal; }
    public void setVille(String ville) { this.ville = ville; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setCompteCourant(CompteCourant compteCourant) { this.compteCourant = compteCourant; }
    public void setCompteEpargne(CompteEpargne compteEpargne) { this.compteEpargne = compteEpargne; }
    public void setCarte(CarteBancaire carte) { this.carte = carte; }
}
