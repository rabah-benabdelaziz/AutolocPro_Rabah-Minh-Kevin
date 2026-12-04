package clients;

public class Particulier extends Client {
    private boolean estAssurePlusUnAn;

    public Particulier() {
        super();
        estAssurePlusUnAn = false;
        System.out.println("Constructeur par défaut de Particulier appelé");
    }

    public Particulier(String nom, String prenom, String numeroPermis, String telephone,
                       int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
        System.out.println("Constructeur d'initialisation de Particulier appelé");
    }

    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) {
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    @Override
    public double calculerRemise() {
        return 0.05;
    }

    @Override
    public String toString() {
        return super.toString() + " - Particulier - assuré depuis plus d'un an : "
                + (estAssurePlusUnAn ? "oui" : "non");
    }
}
