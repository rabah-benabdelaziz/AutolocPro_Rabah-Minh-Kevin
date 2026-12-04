package app;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

import java.util.Locale;
import java.util.Scanner;


public class MenuPrincipal {

    private static final Scanner sc = new Scanner(System.in).useLocale(Locale.US);


    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(30, 30, 100);
        preremplir(agence);

        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1:
                    ajouterVehicule(agence);
                    break;
                case 2:
                    ajouterClient(agence);
                    break;
                case 3:
                    louerVehicule(agence);
                    break;
                case 4:
                    agence.retournerVehicule(lireTexte("Immatriculation du véhicule rendu : "));
                    break;
                case 5:
                    agence.afficherFlotte();
                    break;
                case 6:
                    agence.afficherVehiculesDisponibles();
                    break;
                case 7:
                    agence.afficherVehiculesAEntretenir();
                    break;
                case 8:
                    agence.effectuerEntretien(lireTexte("Immatriculation du véhicule à entretenir : "));
                    break;
                case 9:
                    agence.afficherStatistiques();
                    break;
                case 10:
                    agence.afficherCatalogueParCategorie();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Erreur : choix invalide (" + choix + ")");
            }
        } while (choix != 0);

        sc.close();
    }

    private static void afficherMenu() {
        System.out.println();
        System.out.println("========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
    }

    private static int lireEntier(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.println("Erreur : veuillez saisir un nombre entier.");
            sc.next();
            System.out.print(message);
        }
        int valeur = sc.nextInt();
        sc.nextLine();
        return valeur;
    }

    private static double lireDouble(String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            System.out.println("Erreur : veuillez saisir un nombre (ex : 45.5).");
            sc.next();
            System.out.print(message);
        }
        double valeur = sc.nextDouble();
        sc.nextLine();
        return valeur;
    }

    private static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static boolean lireOuiNon(String message) {
        String reponse;
        do {
            reponse = lireTexte(message + " (o/n) : ").toLowerCase();
        } while (!reponse.equals("o") && !reponse.equals("n"));
        return reponse.equals("o");
    }

    private static void ajouterVehicule(AgenceLocation agence) {
        System.out.println("1. Voiture  2. Moto  3. Utilitaire  4. Véhicule de luxe");
        int type = lireEntier("Catégorie : ");
        if (type < 1 || type > 4) {
            System.out.println("Erreur : catégorie invalide");
            return;
        }
        String immat = lireTexte("Immatriculation : ");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDouble("Tarif journalier : ");

        Vehicule v;
        switch (type) {
            case 1:
                v = new Voiture(immat, marque, modele, tarif,
                        lireEntier("Nombre de places : "),
                        lireTexte("Carburant : "),
                        lireOuiNon("Boîte automatique ?"));
                break;
            case 2:
                v = new Moto(immat, marque, modele, tarif, lireEntier("Cylindrée (cm3) : "));
                break;
            case 3:
                v = new Utilitaire(immat, marque, modele, tarif,
                        lireDouble("Volume de chargement (m3) : "),
                        lireDouble("Capacité de charge (kg) : "));
                break;
            default:
                v = new VehiculeLuxe(immat, marque, modele, tarif,
                        lireEntier("Nombre de places : "),
                        lireTexte("Carburant : "),
                        lireOuiNon("Boîte automatique ?"),
                        lireOuiNon("Chauffeur inclus ?"),
                        lireTexte("Options (séparées par des virgules) : ").split("\\s*,\\s*"));
        }
        agence.ajouterVehicule(v);
    }

    private static void ajouterClient(AgenceLocation agence) {
        System.out.println("1. Particulier  2. Entreprise");
        int type = lireEntier("Type de client : ");
        if (type != 1 && type != 2) {
            System.out.println("Erreur : type invalide");
            return;
        }
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String permis = lireTexte("Numéro de permis : ");
        String tel = lireTexte("Téléphone : ");
        int annee = lireEntier("Année de naissance : ");

        Client c;
        if (type == 1) {
            c = new Particulier(nom, prenom, permis, tel, annee,
                    lireOuiNon("Assuré depuis plus d'un an ?"));
        } else {
            c = new Entreprise(nom, prenom, permis, tel, annee,
                    lireTexte("Raison sociale : "),
                    lireTexte("SIRET : "));
        }
        agence.ajouterClient(c);
    }

    private static void louerVehicule(AgenceLocation agence) {
        Client c = agence.rechercherClientParPermis(lireTexte("Numéro de permis du client : "));
        Vehicule v = agence.rechercherParImmatriculation(lireTexte("Immatriculation du véhicule : "));
        int debut = lireEntier("Jour de début : ");
        int duree = lireEntier("Durée (jours) : ");
        if (duree <= 0) {
            System.out.println("Erreur : durée invalide, location refusée");
            return;
        }
        agence.louerVehicule(c, v, debut, duree);
    }

    private static void preremplir(AgenceLocation agence) {
        agence.ajouterClient(new Particulier("Leroy", "Emma", "PERM-22222", "0622222222", 2000, true));
        agence.ajouterClient(new Entreprise("Bernard", "Luc", "PERM-33333", "0633333333", 1975,
                "TransExpress", "12345678900012"));

        agence.ajouterVehicule(new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false));
        agence.ajouterVehicule(new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689));
        agence.ajouterVehicule(new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200));
        agence.ajouterVehicule(new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4,
                "Essence", true, true, new String[]{"WiFi", "Bar"}));
        Vehicule usee = new Voiture("AA-555-BB", "Toyota", "Yaris", 30.0, 5, "Hybride", true);
        usee.rouler(15000);
        agence.ajouterVehicule(usee);

        System.out.println("\n>>> Jeu de données de démonstration chargé.");
    }
}