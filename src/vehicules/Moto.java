package vehicules;

import interfaces.Maintenable;

/** Représente une moto de location. */
public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    /** Crée une moto avec des valeurs par défaut. */
    public Moto() {
        super();
        this.cylindree = 0;
        System.out.println("Constructeur par défaut de Moto appelé");
    }

    /**
     * Calcule le tarif sans remise de durée.
     * @param nbJours durée de location
     * @return montant total en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
    }

    /** {@return catégorie du véhicule} */
    @Override
    public String getCategorie() {
        return "Moto";
    }

    /** {@inheritDoc} */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /** {@inheritDoc} */
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    /** {@inheritDoc} */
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

    /**
     * Crée une moto avec ses caractéristiques.
     * @param immat immatriculation
     * @param marque marque
     * @param modele modèle
     * @param tarif tarif journalier
     * @param cylindree cylindrée en cm3
     */
    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
        System.out.println("Constructeur d'initialisation de Moto appelé");
    }

    /** {@return cylindrée en cm3} */
    public int getCylindree() {
        return cylindree;
    }

    /** Modifie la cylindrée.
     * @param cylindree nouvelle cylindrée en cm3 */
    public void setCylindree(int cylindree) {
        if (cylindree < 0) {
            System.out.println("Erreur : cylindrée négative refusée (" + cylindree + ")");
        } else {
            this.cylindree = cylindree;
        }
    }

    /** {@return true si la cylindrée dépasse 125 cm3} */
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    /** {@return description de la moto} */
    @Override
    public String toString() {
        return super.toString() + " - " + cylindree + " cm3";
    }
}
