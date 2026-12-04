package vehicules;

import interfaces.Maintenable;

/** Représente un véhicule destiné au transport de charges. */
public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    /** Crée un utilitaire avec des valeurs par défaut. */
    public Utilitaire() {
        super();
        volumeChargement = 0.0;
        capaciteCharge = 0.0;
        System.out.println("Constructeur par défaut de Utilitaire appelé");
    }

    /**
     * Calcule le tarif avec les frais fixes de 20 euros.
     * @param nbJours durée de location
     * @return montant total en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours + 20;
    }

    /** {@return catégorie du véhicule} */
    @Override
    public String getCategorie() {
        return "Utilitaire";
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
     * Crée un utilitaire avec ses caractéristiques de chargement.
     * @param immat immatriculation
     * @param marque marque
     * @param modele modèle
     * @param tarif tarif journalier
     * @param volume volume de chargement en m3
     * @param capacite charge maximale en kg
     */
    public Utilitaire(String immat, String marque, String modele, double tarif,
                      double volume, double capacite) {
        super(immat, marque, modele, tarif);
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        System.out.println("Constructeur d'initialisation de Utilitaire appelé");
    }

    /** {@return volume de chargement en m3} */
    public double getVolumeChargement() {
        return volumeChargement;
    }

    /** Modifie le volume de chargement.
     * @param volumeChargement nouveau volume en m3 */
    public void setVolumeChargement(double volumeChargement) {
        if (volumeChargement < 0) {
            System.out.println("Erreur : volume négatif refusé (" + volumeChargement + ")");
        } else {
            this.volumeChargement = volumeChargement;
        }
    }

    /** {@return charge maximale en kg} */
    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    /** Modifie la capacité de charge.
     * @param capaciteCharge nouvelle charge maximale en kg */
    public void setCapaciteCharge(double capaciteCharge) {
        if (capaciteCharge < 0) {
            System.out.println("Erreur : capacité négative refusée (" + capaciteCharge + ")");
        } else {
            this.capaciteCharge = capaciteCharge;
        }
    }

    /**
     * Vérifie si une charge peut être transportée.
     * @param poidsKg poids de la charge en kg
     * @return true si la capacité est suffisante
     */
    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    /** {@return description de l'utilitaire} */
    @Override
    public String toString() {
        return super.toString() + " - " + volumeChargement + " m3 - charge max " + capaciteCharge + " kg";
    }
}
