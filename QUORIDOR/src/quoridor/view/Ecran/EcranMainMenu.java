package quoridor.view.Ecran;

import quoridor.controller.QuoridorController;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Dimension2D;

/** Fenêtre principale : affiche un seul écran (JPanel) à la fois. */
public class EcranMainMenu extends JFrame {
    private QuoridorController m_controller;
    private JPanel m_ecran_actuel;
    private JLabel lblTitre;

    public EcranMainMenu(QuoridorController controller) {
        super( "ayoub" );
        setSize( 750, 900 );
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        add(panel);
        panel.add(Box.createVerticalStrut(20)); // 20px d'espace fixe

        JLabel lblTitle = new JLabel("PROJET SAE QUORIDOR");
        lblTitle.setFont(lblTitle.getFont().deriveFont(32f));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTitle);
        panel.add(Box.createVerticalStrut(20)); // 20px d'espace fixe

        // Main Buttons
        JButton btnQuoridor = createMenuButton("Lancer une partie");
        //btnQuoridor.addActionListener(actionEvent -> {
        //    m_controller.setFenetre(new EcranSettings(m_controller));
        //});;
        JButton btnQuitter = createMenuButton("Quitter");

        panel.add(btnQuoridor);
        panel.add(btnQuitter);

        setVisible( true );
    }

    private JButton createMenuButton(String texte) {
        Dimension btnDimensions = new Dimension(200, 50);
        JButton bouton = new JButton(texte);
        bouton.setMinimumSize(btnDimensions);
        bouton.setPreferredSize(btnDimensions);
        bouton.setMaximumSize(btnDimensions);
        bouton.setAlignmentX(Component.CENTER_ALIGNMENT);
        bouton.setFont(bouton.getFont().deriveFont(18f));
        bouton.setBackground(new Color(255, 177, 65));
        bouton.setBorder(BorderFactory.createLineBorder(new Color(229, 157, 55), 2));
        return bouton;
    }

    /** Remplace l'écran affiché par ecran_panel. */
    public void changeEcran(JPanel ecran_panel) {
        // TODO
    }
}
