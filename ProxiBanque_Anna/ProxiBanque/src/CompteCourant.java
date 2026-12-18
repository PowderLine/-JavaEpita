public class CompteCourant extends Compte {
    private double decouvert = 1000;

    public CompteCourant(String numero, double solde, String dateOuverture) {
        super(numero, solde, dateOuverture);
    }

    @Override
    public boolean peutRetirer(double montant) {
        return getSolde() - montant >= -decouvert;
    }

    public void setDecouvert(double decouvert) {
        this.decouvert = decouvert;
    }
}
