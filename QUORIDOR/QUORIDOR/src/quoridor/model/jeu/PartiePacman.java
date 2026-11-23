package quoridor.model.jeu;

import java.util.List;

/** Partie en mode Pacman : Pacman, Pac-gommes, vies et scores. */
public class PartiePacman extends Partie {

    private int m_position_pacman;                 // numéro de case
    private List<Integer> m_positions_pac_gommes;  // numéros des cases avec une Pac-gomme
    private int m_nb_vies_pacman;
    private int m_nb_gommes_prises;                // score de Pacman
    private int m_nb_pacman_touche;                // score des fantômes

    public PartiePacman(Parametres parametres) {
        super(parametres);
        // TODO : placer Pacman, les Pac-gommes, initialiser les vies et les compteurs
    }

    /** Fait avancer Pacman, gère les Pac-gommes mangées et les collisions avec les fantômes. */
    @Override
    protected void actionsFinDeTour() {
        // TODO
    }

    /**
     * @return true si Pacman a mangé toutes les Pac-gommes (victoire de Pacman)
     *         ou n'a plus de vies (victoire des fantômes)
     */
    @Override
    protected boolean verifierFinDePartie() {
        // TODO
        return false;
    }
}
