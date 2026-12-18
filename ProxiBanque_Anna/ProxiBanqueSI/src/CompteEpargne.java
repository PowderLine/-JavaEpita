public class CompteEpargne extends Compte {
    private double taux = 0.03;

    public CompteEpargne(String numero, double solde, String dateOuverture) {
        super(numero, solde, dateOuverture);
    }
}
