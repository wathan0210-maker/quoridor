package quoridor.model.jeu;

/**
 * Façon de jouer de l'ordinateur (patron Stratégie).
 * Chaque niveau d'IA (aléatoire, vers l'avant, plus court chemin...) = une nouvelle classe.
 */
public interface StrategieOrdinateur {

    /** Choisit et joue un coup pour joueur dans partie (via partie.deplacerPion ou partie.poserMur). */
    void jouer(Partie partie, Joueur joueur);
}
