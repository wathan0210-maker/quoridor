package quoridor.controller;

import quoridor.model.jeu.Parametres;
import quoridor.model.jeu.Partie;
import quoridor.view.Ecran.EcranMainMenu;

import javax.swing.*;

/**
 * Reçoit les actions de la vue et les traduit en actions sur le modèle.
 * Crée la bonne sous-classe de Partie (PartieQuoridor ou PartiePacman) selon les paramètres.
 */
public class QuoridorController {

    private Partie m_partie;            // null tant qu'aucune partie n'est lancée
    private JFrame m_fenetre;

    public QuoridorController() {
    }

    /** Relie le contrôleur à la fenêtre principale (appelé depuis Main). */
    public void setFenetre(JFrame fenetre) {
        m_fenetre = fenetre;
    }

    /**
     * Crée une PartieQuoridor ou une PartiePacman selon parametres.estModePacMan(),
     * affiche l'écran de jeu correspondant, l'abonne à la partie puis la commence.
     */
    public void lancerPartie(Parametres parametres) {
        // TODO
    }

    /** Clic sur la case (ligne, colonne) : tente d'y déplacer le pion du joueur courant. */
    public void clicCase(int ligne, int colonne) {
        // TODO
    }

    /** Clic sur l'emplacement de mur (ligne, colonne) : tente d'y poser un mur. */
    public void clicMur(int ligne, int colonne, boolean horizontal) {
        // TODO
    }

    /** Relance une partie sans redémarrer l'application (C6 niveau 2). */
    public void recommencer() {
        // TODO
    }
}
