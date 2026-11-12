import java.util.*;

public class Graphe {

    private final Map<Sommet, Set<Arete>> m_adjacence = new LinkedHashMap<>();

    // --- Sommets ---

    public boolean ajouterSommet(Sommet s) {
        if (m_adjacence.containsKey(s)) return false;
        m_adjacence.put(s, new LinkedHashSet<>());
        return true;
    }

    public void supprimerSommet(Sommet s) {
        Set<Arete> aretes = m_adjacence.get(s);
        if (aretes == null) return;

        for (Arete e : new ArrayList<>(aretes)) {
            m_adjacence.get(e.autre(s)).remove(e);
        }
        m_adjacence.remove(s);
    }

    public boolean contient(Sommet s) {
        return m_adjacence.containsKey(s);
    }

    public Set<Sommet> getSommets() {
        return Collections.unmodifiableSet(m_adjacence.keySet());
    }

    // --- Arêtes ---

    public boolean ajouterArete(Sommet a, Sommet b) {
        return ajouterArete(a, b, 1);
    }

    public boolean ajouterArete(Sommet a, Sommet b, int poids) {
        if (!contient(a) || !contient(b)) {
            throw new IllegalArgumentException("Sommet absent du graphe");
        }
        if (a.equals(b)) {
            throw new IllegalArgumentException("Les boucles ne sont pas autorisées");
        }
        Arete e = new Arete(a, b);
        if (m_adjacence.get(a).contains(e)) return false;
        m_adjacence.get(a).add(e);
        m_adjacence.get(b).add(e);
        return true;
    }

    public boolean supprimerArete(Sommet a, Sommet b) {
        if (!contient(a) || !contient(b)) return false;
        Arete e = new Arete(a, b);
        boolean retiree = m_adjacence.get(a).remove(e);
        m_adjacence.get(b).remove(e);
        return retiree;
    }

    public boolean existeArete(Sommet a, Sommet b) {
        return contient(a) && m_adjacence.get(a).contains(new Arete(a, b));
    }

    public Set<Arete> getAretes() {
        Set<Arete> toutes = new LinkedHashSet<>();
        for (Set<Arete> s : m_adjacence.values()) toutes.addAll(s);
        return toutes;
    }

    // --- Voisinage ---

    public List<Sommet> voisins(Sommet s) {
        List<Sommet> res = new ArrayList<>();
        for (Arete e : m_adjacence.getOrDefault(s, Set.of())) {
            res.add(e.autre(s));
        }
        return res;
    }

    public int degre(Sommet s) {
        return m_adjacence.getOrDefault(s, Set.of()).size();
    }

    // --- Parcours ---

    /** Plus court chemin en nombre d'arêtes (BFS). Liste vide s'il n'y a pas de chemin. */
    public List<Sommet> plusCourtChemin(Sommet depart, Sommet arrivee) {
        if (!contient(depart) || !contient(arrivee)) return List.of();

        Map<Sommet, Sommet> parent = new HashMap<>();
        Deque<Sommet> file = new ArrayDeque<>();
        parent.put(depart, null);
        file.add(depart);

        while (!file.isEmpty()) {
            Sommet courant = file.poll();
            if (courant.equals(arrivee)) break;
            for (Sommet v : voisins(courant)) {
                if (!parent.containsKey(v)) {
                    parent.put(v, courant);
                    file.add(v);
                }
            }
        }

        if (!parent.containsKey(arrivee)) return List.of();

        LinkedList<Sommet> chemin = new LinkedList<>();
        for (Sommet s = arrivee; s != null; s = parent.get(s)) {
            chemin.addFirst(s);
        }
        return chemin;
    }

    public boolean existeChemin(Sommet depart, Sommet arrivee) {
        return !plusCourtChemin(depart, arrivee).isEmpty();
    }

    // --- Utilitaire : grille (utile pour un plateau) ---

    /** Grille taille x taille, sommet d'id = ligne * taille + colonne, voisins haut/bas/gauche/droite. */
    public static Graphe creerGrille(int taille) {
        Graphe g = new Graphe();
        for (int i = 0; i < taille * taille; i++) {
            g.ajouterSommet(new Sommet(i));
        }
        for (int l = 0; l < taille; l++) {
            for (int c = 0; c < taille; c++) {
                Sommet s = new Sommet(l * taille + c);
                if (c + 1 < taille) g.ajouterArete(s, new Sommet(l * taille + c + 1));
                if (l + 1 < taille) g.ajouterArete(s, new Sommet((l + 1) * taille + c));
            }
        }
        return g;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Sommet, Set<Arete>> entry : m_adjacence.entrySet()) {
            sb.append(entry.getKey()).append(" -> ").append(voisins(entry.getKey())).append('\n');
        }
        return sb.toString();
    }
}