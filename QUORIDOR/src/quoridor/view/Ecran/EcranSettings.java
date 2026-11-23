package quoridor.view.Ecran;

import quoridor.controller.QuoridorController;

import javax.swing.JPanel;

/**
 * Écran de configuration : taille de la grille, nombre de murs, mode de jeu,
 * nombre de joueurs, contre l'ordinateur ou non.
 * Le bouton de validation crée un Parametres et appelle controller.lancerPartie(...).
 */
public class EcranSettings extends JPanel {

    private QuoridorController m_controller;

    public EcranSettings(QuoridorController controller) {
        // TODO
    }
}
