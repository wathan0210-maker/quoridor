package quoridor;

public class Sommet {

    private final int id;

    public Sommet(int id) {
        this.id = id;
    }

    public int getId() { return id; }

    @Override
    public boolean equals(Object o) {
        return o instanceof Sommet s && s.id == id;
    }

    @Override
    public int hashCode() { return Integer.hashCode(id); }

    @Override
    public String toString() { return "Sommet : " + id; }
}