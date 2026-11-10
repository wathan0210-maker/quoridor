import java.util.*;

public class Graphe {

    private int m_nbSommet;
    private int m_nbArete;

    public Graphe(int nbSommet, int nbArete){
        this.m_nbSommet = nbSommet;
        this.m_nbArete = nbArete;
    }

    

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Sommet, Set<Arete>> entry : adjacence.entrySet()) {
            sb.append(entry.getKey()).append(" -> ").append(voisins(entry.getKey())).append('\n');
        }
        return sb.toString();
    }
}