package quoridor.model.jeu;

import quoridor.utils.Math.Sommet;

import java.util.List;

/** Joueur dont les actions viennent des clics de la vue. */
public class JoueurHumain extends Joueur {

    private String m_nom;
    private List<Sommet> m_sommets_de_victoire;   // cases du bord opposé au départ

    public JoueurHumain(int id, String nom, Sommet position, List<Sommet> victoire, int nbMurs) {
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

    /** @return false : un humain n'est pas un ordinateur */
    public boolean estOrdinateur() {
        // TODO
        return false;
    }
}
