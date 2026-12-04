package location;

import clients.Client;
import vehicules.Vehicule;

public class AgenceLocation {
    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules;
    private int nbClients;
    private int nbContrats;

    public AgenceLocation(int capV, int capC, int capCo) {
        flotte = new Vehicule[capV];
        clients = new Client[capC];
        contrats = new ContratLocation[capCo];
        nbVehicules = 0;
        nbClients = 0;
        nbContrats = 0;
    }

    public int getNbVehicules() {
        return nbVehicules;
    }

    public int getNbClients() {
        return nbClients;
    }

    public int getNbContrats() {
        return nbContrats;
    }

    public boolean ajouterVehicule(Vehicule v) {
        if (v == null) {
            System.out.println("Erreur : véhicule null refusé");
            return false;
        }
        if (nbVehicules >= flotte.length) {
            System.out.println("Erreur : flotte pleine, impossible d'ajouter " + v.getImmatriculation());
            return false;
        }
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].equals(v)) {
                System.out.println("Erreur : le véhicule " + v.getImmatriculation() + " existe déjà");
                return false;
            }
        }
        flotte[nbVehicules] = v;
        nbVehicules++;
        System.out.println("Véhicule ajouté : " + v.getImmatriculation());
        return true;
    }

    public boolean ajouterClient(Client c) {
        if (c == null) {
            System.out.println("Erreur : client null refusé");
            return false;
        }
        if (nbClients >= clients.length) {
            System.out.println("Erreur : liste de clients pleine, impossible d'ajouter " + c.getNom());
            return false;
        }
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].equals(c)) {
                System.out.println("Erreur : un client avec le permis " + c.getNumeroPermis() + " existe déjà");
                return false;
            }
        }
        clients[nbClients] = c;
        nbClients++;
        System.out.println("Client ajouté : " + c.getNom() + " " + c.getPrenom());
        return true;
    }

    public Vehicule rechercherParImmatriculation(String immat) {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getImmatriculation().equals(immat)) {
                return flotte[i];
            }
        }
        return null;
    }

    public Client rechercherClientParPermis(String numeroPermis) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumeroPermis().equals(numeroPermis)) {
                return clients[i];
            }
        }
        return null;
    }

    public void afficherFlotte() {
        System.out.println(" Flotte complète (" + nbVehicules + " véhicules) ");
        if (nbVehicules == 0) {
            System.out.println("Aucun véhicule");
        }
        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
        }
    }

    public void afficherVehiculesDisponibles() {
        System.out.println("Véhicules disponibles ");
        int compteur = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].estDisponiblePourReservation()) {
                System.out.println(flotte[i]);
                compteur++;
            }
        }
        if (compteur == 0) {
            System.out.println("Aucun véhicule disponible");
        }
    }

    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree) {
        if (c == null || v == null) {
            System.out.println("Erreur : client ou véhicule introuvable, location refusée");
            return null;
        }
        if (!v.estDisponiblePourReservation()) {
            System.out.println("Erreur : le véhicule " + v.getImmatriculation()
                    + " n'est pas disponible (" + v.getEtat() + "), location refusée");
            return null;
        }
        if (nbContrats >= contrats.length) {
            System.out.println("Erreur : nombre maximum de contrats atteint, location refusée");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats] = contrat;
        nbContrats++;
        System.out.printf("Location enregistrée : %s loue %s pour %d jour(s), montant %.2f %s%n",
                c.getNom(), v.getImmatriculation(), duree, contrat.calculerMontantTotal(), Vehicule.DEVISE);
        return contrat;
    }

    public boolean retournerVehicule(String immat) {
        for (int i = 0; i < nbContrats; i++) {
            ContratLocation contrat = contrats[i];
            if (!contrat.isCloture() && contrat.getVehicule().getImmatriculation().equals(immat)) {
                contrat.cloturerContrat();
                System.out.printf("Retour enregistré pour %s, montant facturé %.2f %s%n",
                        immat, contrat.calculerMontantTotal(), Vehicule.DEVISE);
                return true;
            }
        }
        System.out.println("Erreur : aucun contrat en cours pour le véhicule " + immat);
        return false;
    }

    public void afficherHistoriqueClient(String numeroPermis) {
        System.out.println("Historique du client " + numeroPermis);
        int compteur = 0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().getNumeroPermis().equals(numeroPermis)) {
                System.out.println(contrats[i]);
                compteur++;
            }
        }
        if (compteur == 0) {
            System.out.println("Aucun contrat pour ce client");
        }
    }
}
