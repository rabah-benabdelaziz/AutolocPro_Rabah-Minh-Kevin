package test;

import clients.Particulier;
import interfaces.Maintenable;
import location.ContratLocation;
import vehicules.*;

public class TestEntretienTarifs {
    public static void main(String[] args) {
        Voiture voiture = new Voiture("TEST-1", "Renault", "Clio", 50, 5, "Essence", false);
        Moto moto = new Moto("TEST-2", "Yamaha", "MT-07", 50, 689);
        Utilitaire utilitaire = new Utilitaire("TEST-3", "Renault", "Master", 50, 12, 1200);
        VehiculeLuxe luxe = new VehiculeLuxe("TEST-4", "Mercedes", "Classe S", 50, 4, "Essence", true, true, null);

        verifier(Math.abs(voiture.calculerTarifLocation(7) - 315) < 0.01, "Tarif voiture");
        verifier(moto.calculerTarifLocation(7) == 350, "Tarif moto");
        verifier(utilitaire.calculerTarifLocation(7) == 370, "Tarif utilitaire");
        verifier(Math.abs(luxe.calculerTarifLocation(7) - 1032.5) < 0.01, "Tarif luxe");

        Vehicule[] flotte = {voiture, moto, utilitaire, luxe};
        for (Vehicule v : flotte) {
            Maintenable m = (Maintenable) v;
            v.rouler(9999);
            verifier(!m.necessiteEntretien(), "Avant le seuil : " + v.getCategorie());
            v.rouler(1);
            verifier(m.necessiteEntretien(), "Seuil atteint : " + v.getCategorie());
            m.effectuerEntretien();
            verifier(!m.necessiteEntretien() && v.isDisponible(), "Entretien : " + v.getCategorie());
        }

        Particulier client = new Particulier("Test", "Kevin", "P-1", "0600000000", 2000, true);
        ContratLocation contrat = new ContratLocation(client, voiture, 1, 7);
        verifier(Math.abs(contrat.calculerMontantTotal() - 299.25) < 0.01, "Montant du contrat");
        verifier(voiture.getEtat() == EtatVehicule.LOUE, "Réservation");
        voiture.effectuerEntretien();
        verifier(voiture.getEtat() == EtatVehicule.LOUE, "Entretien refusé pendant la location");
        contrat.cloturerContrat();
        verifier(contrat.isCloture() && voiture.isDisponible(), "Clôture");

        System.out.println("Tous les tests ont réussi.");
    }

    private static void verifier(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        System.out.println("OK : " + message);
    }
}
