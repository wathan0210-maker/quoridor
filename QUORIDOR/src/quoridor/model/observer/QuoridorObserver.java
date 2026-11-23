package quoridor.model.observer;

/**
 * Événements envoyés par le modèle (Partie) à la vue.
 * Le modèle ne connaît que cette interface : il n'importe aucune classe Swing.
 */
public interface QuoridorObserver {

    /** Appelé au début d'une partie, pour que la vue prépare un plateau taille x taille. */
    void partieCommencee(int taille, int nbJoueurs);

    /** Le pion du joueur idJoueur vient d'arriver sur la case numéro destination. */
    void pionDeplace(int idJoueur, int destination);

    /** Un mur vient d'être posé à l'emplacement (ligne, colonne). */
    void murPose(int ligne, int colonne, boolean horizontal);

    /** C'est maintenant au joueur idJoueur de jouer. */
    void joueurActifChange(int idJoueur);

    /** La partie est finie, vainqueur = nom du gagnant. */
    void partieTerminee(String vainqueur);
}
