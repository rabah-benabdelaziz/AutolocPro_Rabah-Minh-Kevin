package test;

import java.util.Scanner;
import clients.Client;
import interfaces.Maintenable;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

public class TestVehicules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Vehicule v1 = new Voiture();
        v1.afficher();

        System.out.print("Marque : ");
        String marque = sc.nextLine();
        System.out.print("Modèle : ");
        String modele = sc.nextLine();

        Vehicule v2 = new Voiture("245 FDS 612", marque, modele, 150.50, 5, "Essence", false);
        v2.afficher();

        System.out.println("Avant trajet :");
        v2.afficher();
        v2.rouler(250);
        System.out.println("Après 250 km :");
        v2.afficher();

        System.out.println("-------------------------------------------------------------");
        System.out.println("ETAPE 2");
        Vehicule a = new Voiture("EF-456-GH", "Renault", "Clio", 35.0, 5, "Essence", false);
        Vehicule b = new Voiture("EF-456-GH", "Peugeot", "208", 40.0, 5, "Diesel", true);
        System.out.println("a == b : " + (a == b));
        System.out.println("a.equals(b) : " + a.equals(b));

        System.out.println("Test des validations :");
        a.setTarifJournalier(-10.0);
        a.setKilometrage(-500);
        System.out.println(a);

        Vehicule[] tableau = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Voiture("AA-222-BB", "Toyota", "Yaris", 30.0, 5, "Hybride", true),
                new Voiture("AA-333-BB", "Renault", "Megane", 50.0, 5, "Diesel", false)
        };
        System.out.println("Tableau de véhicules :");
        for (Vehicule v : tableau) {
            System.out.println(v);
        }

        System.out.println("Nombre de véhicules créés : " + Vehicule.getCompteurVehicules());
        System.out.println("Devise : " + Vehicule.DEVISE);

        System.out.println("-------------------------------------------------------------");
        System.out.println("ETAPE 3");
        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                        true, new String[]{"WiFi", "Bar"})
        };
        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
            if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println("Peut transporter 1000 kg : " + u.peutTransporter(1000));
            }
        }

        System.out.println("-------------------------------------------------------------");
        System.out.println("ETAPE 4");
        System.out.println("Tarifs pour 3 jours et 7 jours :");
        for (Vehicule v : flotte) {
            System.out.printf("%s %s : 3 jours = %.2f %s, 7 jours = %.2f %s%n",
                    v.getCategorie(), v.getImmatriculation(),
                    v.calculerTarifLocation(3), Vehicule.DEVISE,
                    v.calculerTarifLocation(7), Vehicule.DEVISE);
        }

        System.out.println("Assurance :");
        Vehicule voiture = flotte[0];
        System.out.println("Assuré avant souscription : " + voiture.estAssure());
        voiture.souscrireAssurance(500.0);
        System.out.println("Assuré après souscription : " + voiture.estAssure());
        System.out.printf("Prime journalière : %.2f %s%n", voiture.calculerPrimeAssurance(), Vehicule.DEVISE);

        System.out.println("Réservation :");
        Client client = new Client("Dupont", "Jean", "PERM-12345", "0612345678", 1998);
        voiture.reserver(client, 3);
        System.out.println("Etat après réservation : " + voiture.getEtat());
        voiture.reserver(client, 2);
        voiture.libererReservation();
        System.out.println("Etat après libération : " + voiture.getEtat());

        System.out.println("Véhicule en maintenance non réservable :");
        voiture.setEtat(EtatVehicule.EN_MAINTENANCE);
        System.out.println("Disponible pour réservation : " + voiture.estDisponiblePourReservation());
        voiture.setEtat(EtatVehicule.DISPONIBLE);

        System.out.println("Véhicules à entretenir :");
        flotte[1].rouler(12000);
        for (Vehicule v : flotte) {
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                if (m.necessiteEntretien()) {
                    System.out.println(v);
                }
            }
        }

        sc.close();
    }
}
