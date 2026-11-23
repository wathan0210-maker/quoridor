package quoridor.model.jeu;

import quoridor.utils.Math.Graphe;
import quoridor.utils.Math.Sommet;

public abstract class Joueur {

    private final int m_id;
    private Sommet m_position;
    private int m_nbMurs;

    protected Joueur(int id, Sommet position, int nbMurs) {
        m_id = id;
        m_position = position;
        m_nbMurs = nbMurs;
    }

    public int getId()           { return m_id; }
    public Sommet getPosition()  { return m_position; }
    public int getNbMurs()       { return m_nbMurs; }

    /** Déplacement possible seulement s'il existe une arête (donc pas de mur) vers la case voisine. */
    public boolean peutAller(Graphe g, Sommet destination) {
        return g.existeArete(m_position, destination);
    }

    public boolean deplacer(Graphe g, Sommet destination) {
        if (!peutAller(g, destination)) return false;
        m_position = destination;
        return true;
    }

    public boolean peutPoserMur() {
        return m_nbMurs > 0;
    }

    /** À appeler quand Plateau.poserMur a accepté le mur. */
    public void consommerMur() {
        if (m_nbMurs <= 0) throw new IllegalStateException("Plus de murs pour " + getNom());
        m_nbMurs--;
    }

    public abstract String getNom();

    /** Condition de victoire propre à chaque type de joueur. */
    public abstract boolean aGagne();
}