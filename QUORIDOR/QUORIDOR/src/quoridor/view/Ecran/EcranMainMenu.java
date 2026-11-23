package quoridor.view.Ecran;

import quoridor.controller.QuoridorController;

import javax.swing.JFrame;
import javax.swing.JPanel;

/** Fenêtre principale : affiche un seul écran (JPanel) à la fois. */
public class EcranMainMenu extends JFrame {

    private QuoridorController m_controller;
    private JPanel m_ecran_actuel;

    public EcranMainMenu(QuoridorController controller) {
        // TODO : réglages de la fenêtre, afficher l'écran de configuration au départ
    }

    /** Remplace l'écran affiché par ecran_panel. */
    public void changeEcran(JPanel ecran_panel) {
        // TODO
    }
}
