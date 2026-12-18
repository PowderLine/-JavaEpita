public class Main {
    public static void main(String[] args) {
        ProxiBanqueSI si = new ProxiBanqueSI();

        Gerant gerant = new Gerant("Martin", "Sophie");
        Agence agence = new Agence("AG001", "01/03/2015", gerant);
        si.ajouterAgence(agence);
        Conseiller conseiller = new Conseiller("Durand", "Paul");
        agence.ajouterConseiller(conseiller);

        Client alice = si.creerClient(conseiller, "Dupont", "Alice", "12 rue de Rivoli", "75001", "Paris", "0601020304", false);
        alice.setCompteCourant(new CompteCourant("CC1", 2000, "18/12/2026"));
        alice.setCompteEpargne(new CompteEpargne("CE1", 10000, "18/12/2026"));
        alice.setCarte(new CarteBancaire("Visa Electron"));

        Client bob = si.creerClient(conseiller, "Leroy", "Bob", "5 av Foch", "69006", "Lyon", "0611223344", false);
        bob.setCompteCourant(new CompteCourant("CC2", 300000, "18/12/2026"));
        bob.setCompteEpargne(new CompteEpargne("CE2", 400000, "18/12/2026"));
        bob.setCarte(new CarteBancaire("Visa Premier"));

        Client societe = si.creerClient(conseiller, "Batiplus", "SARL", "1 zone indus", "33000", "Bordeaux", "0556000000", true);
        CompteCourant ccSociete = new CompteCourant("CC3", 0, "18/12/2026");
        ccSociete.setDecouvert(100000);
        societe.setCompteCourant(ccSociete);

        System.out.println("--- Lire / modifier ---");
        si.lireClient(alice);
        si.modifierClient(alice, "8 bd Haussmann", "75009", "Paris", "0699887766");
        si.lireClient(alice);

        System.out.println("--- Virement ---");
        si.virement(alice.getCompteEpargne(), alice.getCompteCourant(), 1500);
        si.virement(alice.getCompteCourant(), bob.getCompteCourant(), 6000);
        si.virement(alice.getCompteCourant(), bob.getCompteCourant(), -50);
        si.virement(societe.getCompteCourant(), bob.getCompteCourant(), 60000);

        System.out.println("--- Credit ---");
        System.out.printf("Credit conso : %.2f euros/mois%n", si.simulationCredit(15000, 0.05, 48));
        System.out.printf("Credit immo : %.2f euros/mois%n", si.simulationCredit(250000, 0.035, 240));

        System.out.println("--- Patrimoine ---");
        si.placement(bob, "Paris", 100000);
        si.placement(bob, "Tokyo", 900000);
        si.placement(alice, "Tokyo", 1000);

        System.out.println("--- Audit ---");
        si.audit(agence);

        System.out.println("--- Suppression ---");
        si.supprimerClient(conseiller, alice);
        System.out.println("Carte active : " + alice.getCarte().isActive());

        System.out.println("--- Agence invalide ---");
        try {
            new Agence("AG1", "18/12/2026", gerant);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
