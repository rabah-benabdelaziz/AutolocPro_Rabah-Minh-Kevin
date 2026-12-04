package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Moto() {
        super();
        this.cylindree = 0;
        System.out.println("Constructeur par défaut de Moto appelé");
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
    }

    @Override
    public String getCategorie() {
        return "Moto";
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        if (etat == EtatVehicule.LOUE) {
            journaliser("entretien impossible : véhicule loué");
            return;
        }
        etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("entretien effectué");
        kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        etat = EtatVehicule.DISPONIBLE;
    }

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
        System.out.println("Constructeur d'initialisation de Moto appelé");
    }

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        if (cylindree < 0) {
            System.out.println("Erreur : cylindrée négative refusée (" + cylindree + ")");
        } else {
            this.cylindree = cylindree;
        }
    }

    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + cylindree + " cm3";
    }
}
