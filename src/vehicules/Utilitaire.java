package vehicules;

public class Utilitaire extends Vehicule {
    private double volumeChargement;
    private double capaciteCharge;

    public Utilitaire() {
        super();
        volumeChargement = 0.0;
        capaciteCharge = 0.0;
        System.out.println("Constructeur par défaut de Utilitaire appelé");
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        return 0;
    }

    @Override
    public String getCategorie() {
        return "";
    }

    public Utilitaire(String immat, String marque, String modele, double tarif,
                      double volume, double capacite) {
        super(immat, marque, modele, tarif);
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        System.out.println("Constructeur d'initialisation de Utilitaire appelé");
    }

    public double getVolumeChargement() {
        return volumeChargement;
    }

    public void setVolumeChargement(double volumeChargement) {
        if (volumeChargement < 0) {
            System.out.println("Erreur : volume négatif refusé (" + volumeChargement + ")");
        } else {
            this.volumeChargement = volumeChargement;
        }
    }

    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    public void setCapaciteCharge(double capaciteCharge) {
        if (capaciteCharge < 0) {
            System.out.println("Erreur : capacité négative refusée (" + capaciteCharge + ")");
        } else {
            this.capaciteCharge = capaciteCharge;
        }
    }

    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + volumeChargement + " m3 - charge max " + capaciteCharge + " kg";
    }
}
