import java.util.ArrayList;

public class ProxiBanqueSI {
    private ArrayList<Agence> agences = new ArrayList<>();

    public void ajouterAgence(Agence agence) {
        agences.add(agence);
    }

    public Client creerClient(Conseiller c, String nom, String prenom, String adresse, String cp, String ville, String tel, boolean entreprise) {
        if (c.getClients().size() >= 10) {
            System.out.println("Erreur : le conseiller a deja 10 clients");
            return null;
        }
        Client client = new Client(nom, prenom, adresse, cp, ville, tel, entreprise);
        c.getClients().add(client);
        return client;
    }

    public void lireClient(Client client) {
        client.afficher();
    }

    public void modifierClient(Client client, String adresse, String cp, String ville, String tel) {
        client.setAdresse(adresse);
        client.setCodePostal(cp);
        client.setVille(ville);
        client.setTelephone(tel);
    }

    public void supprimerClient(Conseiller c, Client client) {
        client.setCompteCourant(null);
        client.setCompteEpargne(null);
        if (client.getCarte() != null) {
            client.getCarte().desactiver();
        }
        c.getClients().remove(client);
        System.out.println("Client " + client.getNom() + " supprime");
    }

    public void virement(Compte source, Compte destination, double montant) {
        if (montant <= 0) {
            System.out.println("Virement refuse : montant invalide");
        } else if (!source.peutRetirer(montant)) {
            System.out.println("Virement refuse : solde insuffisant");
        } else {
            source.debiter(montant);
            destination.crediter(montant);
            System.out.println("Virement de " + montant + " euros effectue");
        }
    }

    public double simulationCredit(double montant, double tauxAnnuel, int mois) {
        double t = tauxAnnuel / 12;
        return montant * t / (1 - Math.pow(1 + t, -mois));
    }

    public void placement(Client client, String bourse, double montant) {
        if (client.totalComptes() <= 500000) {
            System.out.println("Placement refuse : client non fortune");
        } else if (!bourse.equals("Paris") && !bourse.equals("New-York") && !bourse.equals("Tokyo")) {
            System.out.println("Placement refuse : bourse inconnue");
        } else if (!client.getCompteCourant().peutRetirer(montant)) {
            System.out.println("Placement refuse : solde insuffisant");
        } else {
            client.getCompteCourant().debiter(montant);
            System.out.println("Placement de " + montant + " euros a " + bourse);
        }
    }

    public void audit(Agence agence) {
        System.out.println("Audit agence " + agence.getNumero());
        for (Conseiller c : agence.getConseillers()) {
            for (Client client : c.getClients()) {
                double seuil = 5000;
                if (client.isEntreprise()) {
                    seuil = 50000;
                }
                if (client.getCompteCourant() != null && client.getCompteCourant().getSolde() < -seuil) {
                    System.out.println("Alerte : " + client.getNom() + " est debiteur de plus de " + seuil + " euros");
                }
            }
        }
    }
}
