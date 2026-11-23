package quoridor.model.jeu;

import quoridor.model.observer.QuoridorObserver;

import java.util.List;

/**
 * Cœur du modèle : plateau, joueurs, joueur courant, règles et déroulement des tours.
 * Patron de méthode : terminerTour() appelle actionsFinDeTour() et verifierFinDePartie(),
 * redéfinies par PartieQuoridor et PartiePacman.
 */
public abstract class Partie {

    private Parametres m_parametres;
    private Plateau m_plateau;
    private List<Joueur> m_joueurs;               // 2 à 4 joueurs
    private List<QuoridorObserver> m_observers;
    private int m_indice_joueur_courant;          // indice dans m_joueurs
    private boolean m_terminee;

    public Partie(Parametres parametres) {
        // TODO : mémoriser les paramètres, créer le plateau, les joueurs et la liste d'observateurs
    }

    // --- Observateurs ---

    public void addObserver(QuoridorObserver observer) {
        // TODO
    }

    public void removeObserver(QuoridorObserver observer) {
        // TODO
    }

    // --- Actions ---

    /** Démarre la partie et prévient les observateurs (partieCommencee, joueurActifChange). */
    public void commencerPartie() {
        // TODO
    }

    /**
     * Déplace le pion du joueur courant vers la case numéro destination.
     * @return true si le déplacement est valide et a été fait, false sinon
     */
    public boolean deplacerPion(int destination) {
        // TODO
        return false;
    }

    /**
     * Pose un mur pour le joueur courant à l'emplacement (ligne, colonne).
     * @return true si le mur a été posé, false s'il est refusé
     */
    public boolean poserMur(int ligne, int colonne, boolean horizontal) {
        // TODO
        return false;
    }

    // --- Accesseurs ---

    /** @return le joueur dont c'est le tour */
    public Joueur getJoueurCourant() {
        // TODO
        return null;
    }

    /** @return true si la partie est finie */
    public boolean estTerminee() {
        // TODO
        return false;
    }

    // --- Déroulement d'un tour (patron de méthode) ---

    /**
     * Fin de tour commune aux deux modes : actionsFinDeTour(), puis verifierFinDePartie(),
     * puis passage au joueur suivant et notification des observateurs.
     */
    protected void terminerTour() {
        // TODO
    }

    /** Actions propres au mode de jeu à la fin de chaque tour (ex. faire avancer Pacman). */
    protected abstract void actionsFinDeTour();

    /** @return true si la condition de victoire du mode de jeu est remplie */
    protected abstract boolean verifierFinDePartie();
}
