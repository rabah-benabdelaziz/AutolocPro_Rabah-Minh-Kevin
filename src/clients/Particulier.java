package clients;

/** Représente un client particulier de l'agence. */
public class Particulier extends Client {
    private boolean estAssurePlusUnAn;

    /** Crée un particulier avec des valeurs par défaut. */
    public Particulier() {
        super();
        estAssurePlusUnAn = false;
        System.out.println("Constructeur par défaut de Particulier appelé");
    }

    /**
     * Crée un client particulier.
     * @param nom nom du client
     * @param prenom prénom du client
     * @param numeroPermis numéro de permis
     * @param telephone numéro de téléphone
     * @param anneeNaissance année de naissance
     * @param estAssurePlusUnAn ancienneté d'assurance supérieure à un an
     */
    public Particulier(String nom, String prenom, String numeroPermis, String telephone,
                       int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
        System.out.println("Constructeur d'initialisation de Particulier appelé");
    }

    /** {@return true si le client est assuré depuis plus d'un an} */
    public boolean isEstAssurePlusUnAn() {

        return estAssurePlusUnAn;
    }

    /** Modifie l'ancienneté d'assurance.
     * @param estAssurePlusUnAn nouvel état d'ancienneté d'assurance */
    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) {

        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /** {@return remise de 5 % accordée au particulier} */
    @Override
    public double calculerRemise() {
        return 0.05;
    }

    /** {@return description du particulier} */
    @Override
    public String toString() {
        return super.toString() + " - Particulier - assuré depuis plus d'un an : " + (estAssurePlusUnAn ? "oui" : "non");
    }
}
