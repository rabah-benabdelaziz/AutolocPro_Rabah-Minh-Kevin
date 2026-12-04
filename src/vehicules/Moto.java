package vehicules;

public class Moto extends Vehicule {
    private int cylindree;

    public Moto() {
        super();
        this.cylindree = 0;
        System.out.println("Constructeur par défaut de Moto appelé");
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        return 0;
    }

    @Override
    public String getCategorie() {
        return "";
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
