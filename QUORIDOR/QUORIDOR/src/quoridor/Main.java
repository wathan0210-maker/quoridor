package quoridor;

public class Main {

    public static void main(String[] args) {
        Parametres p = new Parametres();
        Plateau plateau = new Plateau(p);
        System.out.println("Plateau " + p.getTaillePlateau() + "x" + p.getTaillePlateau()
                + " : " + plateau.getM_graphe().getSommets().size() + " sommets");
    }
}
