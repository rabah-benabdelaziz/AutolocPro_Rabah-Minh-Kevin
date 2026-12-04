package test;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

public class TestAgence {
    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(10, 10, 20);

        System.out.println("-------------------------------------------------------------");
        System.out.println("AJOUT DES VEHICULES");
        Vehicule voiture = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        Vehicule moto = new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689);
        Vehicule utilitaire = new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200);
        Vehicule luxe = new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                true, new String[]{"WiFi", "Bar"});
        Vehicule voitureUsee = new Voiture("AA-555-BB", "Toyota", "Yaris", 30.0, 5, "Hybride", true);
        voitureUsee.rouler(15000);

        agence.ajouterVehicule(voiture);
        agence.ajouterVehicule(moto);
        agence.ajouterVehicule(utilitaire);
        agence.ajouterVehicule(luxe);
        agence.ajouterVehicule(voitureUsee);
        agence.ajouterVehicule(new Voiture("AA-111-BB", "Renault", "Clio", 35.0, 5, "Diesel", false));

        System.out.println("-------------------------------------------------------------");
        System.out.println("AJOUT DES CLIENTS");
        Client particulier = new Particulier("Leroy", "Emma", "PERM-22222", "0622222222", 2000, true);
        Client entreprise = new Entreprise("Bernard", "Luc", "PERM-33333", "0633333333", 1975,
                "TransExpress", "12345678900012");
        agence.ajouterClient(particulier);
        agence.ajouterClient(entreprise);
        agence.ajouterClient(new Particulier("Autre", "Nom", "PERM-22222", "0600000000", 1990, false));

        System.out.println("-------------------------------------------------------------");
        System.out.println("RECHERCHES");
        System.out.println("Recherche AA-222-BB : " + agence.rechercherParImmatriculation("AA-222-BB"));
        System.out.println("Recherche ZZ-999-ZZ : " + agence.rechercherParImmatriculation("ZZ-999-ZZ"));
        System.out.println("Recherche PERM-33333 : " + agence.rechercherClientParPermis("PERM-33333"));

        System.out.println("-------------------------------------------------------------");
        agence.afficherFlotte();

        System.out.println("-------------------------------------------------------------");
        System.out.println("LOCATIONS");
        ContratLocation contrat1 = agence.louerVehicule(particulier, voiture, 10, 7);
        ContratLocation contrat2 = agence.louerVehicule(entreprise, utilitaire, 12, 3);
        ContratLocation refuse = agence.louerVehicule(entreprise, voiture, 15, 2);
        System.out.println("Location d'un véhicule déjà loué refusée : " + (refuse == null));

        System.out.println("-------------------------------------------------------------");
        agence.afficherVehiculesDisponibles();

        System.out.println("-------------------------------------------------------------");
        agence.afficherVehiculesAEntretenir();
        agence.effectuerEntretien("AA-555-BB");
        agence.effectuerEntretien("AA-444-BB");
        agence.afficherVehiculesAEntretenir();

        System.out.println("-------------------------------------------------------------");
        System.out.println("RETOURS");
        agence.retournerVehicule("AA-111-BB");
        agence.retournerVehicule("AA-111-BB");

        System.out.println("-------------------------------------------------------------");
        agence.afficherStatistiques();

        System.out.println("-------------------------------------------------------------");
        agence.compterVehiculesParCategorie();

        System.out.println("-------------------------------------------------------------");
        agence.afficherCatalogueParCategorie();

        System.out.println("-------------------------------------------------------------");
        agence.afficherHistoriqueClient("PERM-22222");
        agence.afficherHistoriqueClient("PERM-33333");

        System.out.println("-------------------------------------------------------------");
        System.out.println("Contrat 1 clôturé : " + contrat1.isCloture());
        System.out.println("Contrat 2 clôturé : " + contrat2.isCloture());
    }
}
