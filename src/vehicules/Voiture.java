package vehicules;

import interfaces.Maintenable;

/** Représente une voiture de location. */
public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    /** Crée une voiture avec des valeurs par défaut. */
    public Voiture() {
        super();
        nombrePlaces = 5;
        typeCarburant = "N/A";
        boiteAutomatique = false;
        System.out.println("Constructeur par défaut de Voiture appelé");
    }

    /**
     * Calcule le tarif avec une remise dès sept jours.
     * @param nbJours durée de location
     * @return montant total en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double montant = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            montant = montant * 0.90;
        }
        return montant;
    }

    /** {@return catégorie du véhicule} */
    @Override
    public String getCategorie() {
        return "Voiture";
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
     * Crée une voiture avec ses caractéristiques.
     * @param immat immatriculation
     * @param marque marque
     * @param modele modèle
     * @param tarif tarif journalier
     * @param places nombre de places
     * @param carburant type de carburant
     * @param auto boîte automatique
     */
    public Voiture(String immat, String marque, String modele, double tarif,int places, String carburant, boolean auto) {
        super(immat,marque,modele,tarif);
        this.nombrePlaces=places;
        this.typeCarburant=carburant;
        this.boiteAutomatique=auto;
        System.out.println("Constructeur d'initialisation de Voiture appelé");
    }
    /** {@return nombre de places} */
    public int getNombrePlaces() {
        return nombrePlaces;
    }

    /** Modifie le nombre de places.
     * @param nombrePlaces nouveau nombre de places */
    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    /** {@return type de carburant} */
    public String getTypeCarburant() {
        return typeCarburant;
    }

    /** Modifie le carburant.
     * @param typeCarburant nouveau type de carburant */
    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }

    /** {@return true si la boîte est automatique} */
    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }

    /** Modifie le type de boîte.
     * @param boiteAutomatique état de la boîte automatique */
    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    /** {@return description de la voiture} */
    @Override
    public String toString() {
        return super.toString() + " " + nombrePlaces + " places ," + typeCarburant+ " ,boîte " +(boiteAutomatique ? "automatique" : "manuelle");
    }
}
