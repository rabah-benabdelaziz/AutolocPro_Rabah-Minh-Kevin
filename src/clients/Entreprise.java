package clients;

/** Représente un client professionnel de l'agence. */
public class Entreprise extends Client {
    private String raisonSociale;
    private String siret;

    /** Crée une entreprise avec des valeurs par défaut. */
    public Entreprise() {
        super();
        raisonSociale = "N/A";
        siret = "N/A";
        System.out.println("Constructeur par défaut de Entreprise appelé");
    }

    /**
     * Crée un client entreprise.
     * @param nom nom du contact
     * @param prenom prénom du contact
     * @param numeroPermis numéro de permis du contact
     * @param telephone numéro de téléphone
     * @param anneeNaissance année de naissance du contact
     * @param raisonSociale nom de l'entreprise
     * @param siret numéro SIRET
     */
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
        System.out.println("Constructeur d'initialisation de Entreprise appelé");
    }

    /** {@return raison sociale de l'entreprise} */
    public String getRaisonSociale() {

        return raisonSociale;
    }

    /** Modifie la raison sociale.
     * @param raisonSociale nouvelle raison sociale */
    public void setRaisonSociale(String raisonSociale) {

        this.raisonSociale = raisonSociale;
    }

    /** {@return numéro SIRET} */
    public String getSiret() {

        return siret;
    }

    /** {@return remise de 10 % accordée à l'entreprise} */
    @Override
    public double calculerRemise() {

        return 0.10;
    }

    /** {@return description de l'entreprise} */
    @Override
    public String toString() {

        return super.toString() + " - Entreprise " + raisonSociale + " (SIRET " + siret + ")";
    }
}
