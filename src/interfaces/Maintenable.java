package interfaces;

/** Définit les opérations d'entretien d'un véhicule. */
public interface Maintenable {
    /** Intervalle entre deux entretiens, en kilomètres. */
    int KM_ENTRE_ENTRETIENS = 10000;

    /** Fixe le prochain entretien.
     * @param kmProchainEntretien kilométrage du prochain entretien */
    void planifierEntretien(int kmProchainEntretien);

    /** {@return true si le kilométrage prévu est atteint} */
    boolean necessiteEntretien();

    /** Réalise l'entretien et programme le suivant. */
    void effectuerEntretien();
}
