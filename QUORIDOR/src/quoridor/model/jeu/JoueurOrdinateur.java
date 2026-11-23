package quoridor.model.jeu;

import quoridor.utils.Math.Sommet;

import java.util.List;

/** Joueur qui choisit lui-même son coup en déléguant à une StrategieOrdinateur (patron Stratégie). */
public class JoueurOrdinateur extends Joueur {

    private String m_nom;
    private List<Sommet> m_sommets_de_victoire;   // cases du bord opposé au départ
    private StrategieOrdinateur m_strategie;

    public JoueurOrdinateur(int id, String nom, Sommet position, List<Sommet> victoire, int nbMurs,
                            StrategieOrdinateur strategie) {
        super(id, position, nbMurs);
        // TODO
    }

    /** @return le nom du joueur */
    @Override
    public String getNom() {
        // TODO
        return null;
    }

    /** @return true si la position du joueur est une de ses cases de victoire */
    @Override
    public boolean aGagne() {
        // TODO
        return false;
    }

    /** @return true : c'est un ordinateur */
    public boolean estOrdinateur() {
        // TODO
        return false;
    }

    /** Joue un coup (déplacement ou mur) sur la partie, en demandant à la stratégie. */
    public void jouer(Partie partie) {
        // TODO
    }
}
