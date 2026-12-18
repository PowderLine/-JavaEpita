# ProxiBanqueSI

Modélisation UML et implémentation Java du système d'information de la banque ProxiBanque.

## Contenu

```
ProxiBanqueSI/
├── src/   code Java
└── uml/   diagrammes UML (classes + cas d'utilisation)
```

## Fonctionnalités

- Création, lecture, modification et suppression d'un client
- Un conseiller gère au maximum 10 clients
- Compte courant (découvert autorisé de 1 000 €) et compte épargne (taux de 3 %)
- Cartes Visa Electron et Visa Premier
- Virement de compte à compte
- Simulation de crédit consommation et immobilier
- Gestion de patrimoine pour les clients fortunés (plus de 500 000 €) : placements sur les bourses de Paris, New-York et Tokyo
- Audit d'agence : alerte si un particulier est débiteur de plus de 5 000 € ou une entreprise de plus de 50 000 €
- Suppression d'un client : ses comptes sont supprimés et sa carte est désactivée

## Lancer le projet

```bash
cd src
javac *.java
java Main
```

Ou dans IntelliJ : ouvrir le dossier, marquer `src` comme *Sources Root*, puis lancer `Main`.

## Auteur

Anna Bensammar – APPING 2, D1
