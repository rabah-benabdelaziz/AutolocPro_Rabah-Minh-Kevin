package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe() {
        super();
        chauffeurInclus = false;
        options = new String[0];
        System.out.println("Constructeur par défaut de VehiculeLuxe appelé");
    }

    public VehiculeLuxe(String immat, String marque, String modele, double tarif,
                        int places, String carburant, boolean auto,
                        boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        this.chauffeurInclus = chauffeur;
        if (options == null) {
            this.options = new String[0];
        } else {
            this.options = options;
        }
        System.out.println("Constructeur d'initialisation de VehiculeLuxe appelé");
    }

    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double montant = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            montant += 80 * nbJours;
        }
        return montant;
    }

    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    public String[] getOptions() {
        return options;
    }

    public void setOptions(String[] options) {
        if (options == null) {
            this.options = new String[0];
        } else {
            this.options = options;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " - chauffeur " + (chauffeurInclus ? "inclus" : "non inclus")
                + " - options : " + String.join(", ", options);
    }
}
