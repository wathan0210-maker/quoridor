package quoridor.model.jeu;

/** Partie classique : un joueur gagne quand il atteint le bord opposé à son départ. */
public class PartieQuoridor extends Partie {

    public PartieQuoridor(Parametres parametres) {
        super(parametres);
        // TODO
    }

    /** Rien de spécial à faire en mode classique (pour l'instant). */
    @Override
    protected void actionsFinDeTour() {
        // TODO
    }

    /** @return true si un joueur a atteint une de ses cases de victoire */
    @Override
    protected boolean verifierFinDePartie() {
        // TODO
        return false;
    }
}
