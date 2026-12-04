package vehicules;

/** Représente une voiture haut de gamme avec des options premium. */
public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;

    /** Crée un véhicule de luxe avec des valeurs par défaut. */
    public VehiculeLuxe() {
        super();
        chauffeurInclus = false;
        options = new String[0];
        System.out.println("Constructeur par défaut de VehiculeLuxe appelé");
    }

    /**
     * Crée un véhicule de luxe avec ses options.
     * @param immat immatriculation
     * @param marque marque
     * @param modele modèle
     * @param tarif tarif journalier
     * @param places nombre de places
     * @param carburant type de carburant
     * @param auto boîte automatique
     * @param chauffeur chauffeur inclus ou non
     * @param options options premium
     */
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

    /** {@return true si le chauffeur est inclus} */
    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    /**
     * Applique la majoration de luxe et les frais de chauffeur éventuels.
     * @param nbJours durée de location
     * @return montant total en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double montant = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            montant += 80 * nbJours;
        }
        return montant;
    }

    /** {@return catégorie du véhicule} */
    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    /** Modifie l'option chauffeur.
     * @param chauffeurInclus indique si le chauffeur est inclus */
    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    /** {@return options premium} */
    public String[] getOptions() {
        return options;
    }

    /** Modifie les options premium.
     * @param options nouvelles options premium */
    public void setOptions(String[] options) {
        if (options == null) {
            this.options = new String[0];
        } else {
            this.options = options;
        }
    }

    /** {@return description du véhicule de luxe} */
    @Override
    public String toString() {
        return super.toString() + " - chauffeur " + (chauffeurInclus ? "inclus" : "non inclus")
                + " - options : " + String.join(", ", options);
    }
}
