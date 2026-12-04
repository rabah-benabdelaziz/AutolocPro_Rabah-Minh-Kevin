package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

public abstract class Vehicule implements Assurable, Reservable {
    public static final String DEVISE = "EUR";
    private static int compteurVehicules = 0;
    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;
    private double franchise;
    private boolean assure;

    public static int getCompteurVehicules() {
        return compteurVehicules;
    }
    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    public EtatVehicule getEtat() {
        return etat;
    }

    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("Erreur : tarif négatif refusé (" + tarifJournalier + ")");
        } else {
            this.tarifJournalier = tarifJournalier;
        }
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur : kilométrage négatif refusé (" + kilometrage + ")");
        } else {
            this.kilometrage = kilometrage;
        }
    }

    public void setModele(String modele) {

        this.modele = modele;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public Vehicule(){
        immatriculation = "N/A";
        marque = "N/A";
        modele = "N/A";
        kilometrage = 0;
        tarifJournalier= 0.0;
        etat = EtatVehicule.DISPONIBLE;
        compteurVehicules++;
        franchise=0.0;
        assure=false;
        System.out.println("Constructeur par défaut appelé");
    }
    public Vehicule(String immatriculation, String marque,String modele, double tarifJournalier){
        this.immatriculation=immatriculation;
        this.marque=marque;
        this.modele=modele;
        setTarifJournalier(tarifJournalier);
        this.kilometrage = 0;
        etat = EtatVehicule.DISPONIBLE;
        franchise = 0.0;
        assure = false;
        compteurVehicules++;
        System.out.println("Constructeur d'initialisation appelé");
    }
    protected Vehicule(Vehicule v) {
        compteurVehicules++;
        System.out.println("Constructeur de copie appelé");
        if (v == null) {
            System.out.println("Erreur : véhicule à copier null, valeurs par défaut utilisées");
            immatriculation = "N/A";
            marque = "N/A";
            modele = "N/A";
            kilometrage = 0;
            tarifJournalier = 0.0;
            etat = EtatVehicule.DISPONIBLE;
            franchise = 0.0;
            assure = false;
        } else {
            immatriculation = v.immatriculation;
            marque = v.marque;
            modele = v.modele;
            kilometrage = v.kilometrage;
            tarifJournalier = v.tarifJournalier;
            etat = v.etat;
            franchise = v.franchise;
            assure = v.assure;
        }
    }
    public abstract double calculerTarifLocation(int nbJours);
    public abstract String getCategorie();
    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    @Override
    public boolean estAssure() {
        return assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        franchise = montantFranchise;
        assure = true;
        journaliser("assurance souscrite (franchise " + montantFranchise + " " + DEVISE + ")");
    }

    public double getFranchise() {
        return franchise;
    }

    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours) {
        if (!estDisponiblePourReservation()) {
            System.out.println("Erreur : le véhicule " + immatriculation + " n'est pas disponible (" + etat + ")");
            return;
        }
        etat = EtatVehicule.LOUE;
        journaliser("réservé par " + client.getNom() + " " + client.getPrenom() + " pour " + dureeJours + " jour(s)");
    }

    @Override
    public void libererReservation() {
        etat = EtatVehicule.DISPONIBLE;
        journaliser("réservation libérée");
    }

    public void rouler(int km) {
        if (km < 0) {
            System.out.println("Erreur : distance négative refusée (" + km + ")");
        } else {
            kilometrage += km;
        }
    }
    public void afficher(){
        System.out.println("Vehicule{immatriculation='" + immatriculation
                + "', marque='" + marque
                + "', modele='" + modele
                + "', km=" + kilometrage
                + ", tarif=" + tarifJournalier
                + ", etat=" + etat + "}");
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s", immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,etat);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode() {
        return immatriculation.hashCode();
    }
}