package location;

import clients.Client;
import vehicules.Vehicule;

/** Représente la location d'un véhicule par un client. */
public class ContratLocation {
    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    /**
     * Crée un contrat et réserve le véhicule.
     * @param c client de la location
     * @param v véhicule disponible
     * @param dateDebut jour de début de la location
     * @param dureeJours durée de location en jours
     */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        vehicule.reserver(client, dureeJours);
    }

    /** {@return client du contrat} */
    public Client getClient() {
        return client;
    }

    /** {@return véhicule loué} */
    public Vehicule getVehicule() {
        return vehicule;
    }

    /** {@return jour de début de la location} */
    public int getDateDebut() {
        return dateDebut;
    }

    /** {@return durée de location en jours} */
    public int getDureeJours() {
        return dureeJours;
    }

    /** {@return true si le contrat est clôturé} */
    public boolean isCloture() {
        return cloture;
    }

    /** {@return montant total après application de la remise du client} */
    public double calculerMontantTotal() {
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

    /** Clôture la location et libère le véhicule. */
    public void cloturerContrat() {
        if (!cloture) {
            cloture = true;
            vehicule.libererReservation();
        }
    }

    /** {@return description du contrat} */
    @Override
    public String toString() {
        return String.format("Contrat : %s %s - %s - jour %d - %d jour(s) - %.2f %s - %s",
                client.getNom(), client.getPrenom(), vehicule.getImmatriculation(),
                dateDebut, dureeJours, calculerMontantTotal(), Vehicule.DEVISE,
                cloture ? "Clôturé" : "En cours");
    }

    /**
     * Compare les contrats selon le client, le véhicule et la date de début.
     * @param obj objet à comparer
     * @return true si les trois informations sont identiques
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContratLocation autre = (ContratLocation) obj;
        return client.equals(autre.client) && vehicule.equals(autre.vehicule)
                && dateDebut == autre.dateDebut;
    }

    /** {@return code de hachage du contrat} */
    @Override
    public int hashCode() {
        int resultat = client.hashCode();
        resultat = 31 * resultat + vehicule.hashCode();
        return 31 * resultat + dateDebut;
    }
}
