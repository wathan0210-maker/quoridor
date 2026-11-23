package quoridor.view.Ecran;

import quoridor.controller.QuoridorController;
import quoridor.model.observer.QuoridorObserver;

import javax.swing.JPanel;

/**
 * Base des écrans de jeu : dessine le plateau et les murs, transmet les clics au contrôleur
 * et réagit aux notifications du modèle (patron Observateur).
 * Patron de méthode : seul dessinerPions() change selon le mode.
 */
public abstract class EcranDeJeu extends JPanel implements QuoridorObserver {

    private QuoridorController m_controller;

    public EcranDeJeu(QuoridorController controller) {
        // TODO : mémoriser le contrôleur, écouter les clics (-> clicCase / clicMur)
    }

    // --- Notifications du modèle ---

    @Override
    public void partieCommencee(int taille, int nbJoueurs) {
        // TODO
    }

    @Override
    public void pionDeplace(int idJoueur, int destination) {
        // TODO
    }

    @Override
    public void murPose(int ligne, int colonne, boolean horizontal) {
        // TODO
    }

    @Override
    public void joueurActifChange(int idJoueur) {
        // TODO
    }

    @Override
    public void partieTerminee(String vainqueur) {
        // TODO
    }

    // --- Dessin ---

    /** Dessine les pions : pions classiques ou Pacman et fantômes selon le mode. */
    protected abstract void dessinerPions();
}
