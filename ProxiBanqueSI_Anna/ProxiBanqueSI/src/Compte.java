public class Compte {
    private String numero;
    private double solde;
    private String dateOuverture;

    public Compte(String numero, double solde, String dateOuverture) {
        this.numero = numero;
        this.solde = solde;
        this.dateOuverture = dateOuverture;
    }

    public boolean peutRetirer(double montant) {
        return solde >= montant;
    }

    public void debiter(double montant) {
        solde = solde - montant;
    }

    public void crediter(double montant) {
        solde = solde + montant;
    }

    public double getSolde() {
        return solde;
    }
}
