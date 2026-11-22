# Rapport de conception – Quoridor (rendu 1)

Nathan WEISS + Kadir EKICI --> TP4\
11-22-2026

## Introduction

Notre application implémente le jeu Quoridor en Java/Swing, en mode classique (2 ou 4 joueurs, avec ou sans ordinateur) et en mode Pacman, selon une architecture MVC. Ce rapport accompagne le diagramme de classes du rendu 1 : il présente le rôle de chaque classe importante, puis les choix de conception qui les relient.

Le package `model` est pensé pour couvrir tout le développement prévu (tailles 9x9 et 11x11, 8 à 12 murs, 4 joueurs, joueur ordinateur, mode Pacman). Les packages `controller` et `view` ne contiennent pour l'instant que les classes minimales.

## Architecture générale

- L'application suit le découpage MVC imposé :
    - La vue Swing affiche et capte les clics
    - Le contrôleur traduit ces clics en actions sur le modèle
    - Le modèle applique les règles puis prévient la vue de chaque changement

- Un quatrième package, `utils.Math`, regroupe les structures de graphe, indépendantes du jeu

- La classe `Main` crée le contrôleur et la fenêtre principale, puis les relie avec `setFenetre`.

![Diagramme de classes](https://i.ibb.co/fYPThmTd/image.png)

Les flèches pleines sont des appels directs. La flèche en pointillés passe par l'interface `QuoridorObserver` : le modèle n'importe donc aucune classe Swing.

## Rôle des classes importantes

Chaque classe a une seule responsabilité : les règles sont dans `Partie`, l'état du plateau dans `Plateau`, les calculs de chemin dans `Graphe`, et l'affichage dans les écrans.

### Package `model.jeu`

| Classe | Rôle |
| --- | --- |
| `Parametres` | Regroupe la configuration choisie sur l'écran de réglages : mode de jeu, taille du plateau (9 ou 11), nombre de joueurs (2 ou 4), nombre de murs (8, 10 ou 12), partie contre l'ordinateur ou non. Le constructeur sans argument donne les valeurs officielles. |
| `ModeDeJeu` | Énumération des deux modes : `CLASSIQUE` et `PAC_MAN`. |
| `Partie` (abstraite) | Cœur du modèle. Elle connaît le plateau, les joueurs et le joueur courant, vérifie et applique les actions (`deplacerPion`, `poserMur`), enchaîne les tours et prévient les observateurs. |
| `PartieQuoridor` | Partie classique : la fin de partie est détectée quand un joueur atteint le bord opposé à son départ. |
| `PartiePacman` | Partie en mode Pacman : elle ajoute la position de Pacman, les Pac-gommes, les vies, le nombre de gommes mangées et le nombre de fois où Pacman a été touché (scores de fin de partie). |
| `Joueur` (abstraite) | État d'un joueur : nom, position, cases de victoire, murs restants et posés, nombre de déplacements (affichés sur l'écran principal). |
| `JoueurHumain` | Joueur dont les actions viennent des clics. |
| `JoueurOrdinateur` | Joueur qui choisit lui-même son coup en déléguant à une `StrategieOrdinateur`. |
| `StrategieOrdinateur` | Interface d'une façon de jouer pour l'ordinateur. |
| `StrategieAleatoire` | Première stratégie : choix aléatoire entre déplacement et mur (niveau 1 de E1, E2 et E3). |
| `Plateau` | Grille de jeu : mémorise les murs horizontaux et verticaux, refuse un mur posé sur un autre, et tient à jour le graphe des déplacements possibles. |

### Package `model.observer`

| Classe | Rôle |
| --- | --- |
| `QuoridorObserver` | Interface des événements que le modèle envoie : partie commencée, pion déplacé, mur posé, joueur actif changé, partie terminée. |

### Package `controller`

| Classe | Rôle |
| --- | --- |
| `QuoridorController` | Reçoit les actions de la vue (`clicCase`, `clicMur`, `lancerPartie`, `recommencer`), crée la bonne sous-classe de `Partie` selon les paramètres et demande à la fenêtre de changer d'écran. |

### Package `view.Ecran`

| Classe | Rôle |
| --- | --- |
| `EcranMainMenu` | Fenêtre principale (`JFrame`). Elle affiche un seul `JPanel` à la fois et passe de l'un à l'autre avec `changeEcran`. |
| `EcranSettings` | Écran de configuration de la partie. |
| `EcranDeJeu` (abstraite) | Base des écrans de jeu : dessine le plateau, transmet les clics au contrôleur et réagit aux notifications du modèle. |
| `EcranQuoridor` / `EcranPacman` | Dessinent les pions selon le mode (pions classiques, ou Pacman et fantômes). |

### Package `utils.Math`

| Classe | Rôle |
| --- | --- |
| `Sommet` | Une case du plateau, identifiée par un entier (numéro de case). |
| `Arete` | Un passage entre deux cases voisines. |
| `Graphe` | Graphe non orienté des cases : ajout et suppression d'arêtes, voisins, recherche de chemin et de plus court chemin, création d'une grille de taille donnée (`creerGrille`). |

## Logique de conception

Nous avons utilisé quatre patrons, chacun pour un problème précis du sujet, et non pour les placer tous.

### Patrons de conception

| Patron | Où | Pourquoi |
| --- | --- | --- |
| Observateur | `Partie` notifie les `QuoridorObserver` ; `EcranDeJeu` implémente l'interface | Le modèle doit mettre l'affichage à jour sans dépendre de Swing. Il ne connaît qu'une interface, ce qui respecte le MVC et permet de brancher plusieurs vues. |
| Patron de méthode | `Partie.terminerTour()` appelle `actionsFinDeTour()` et `verifierFinDePartie()`, redéfinies dans `PartieQuoridor` et `PartiePacman` | Les deux modes partagent le déroulement d'un tour (passer au joueur suivant, prévenir la vue). Seules la fin de tour (ex. faire avancer Pacman) et la condition de victoire changent. |
| Patron de méthode (vue) | `EcranDeJeu` définit l'affichage commun ; `dessinerPions()` est redéfinie dans `EcranQuoridor` et `EcranPacman` | Le plateau et les murs se dessinent de la même façon ; seuls les pions changent selon le mode. |
| Stratégie | `JoueurOrdinateur` délègue à une `StrategieOrdinateur` | Le sujet demande plusieurs niveaux d'IA (aléatoire, aller vers l'avant, plus court chemin, bloquer l'adversaire). Chaque niveau sera une nouvelle classe, sans modifier `JoueurOrdinateur`. |

La création de la partie est centralisée dans `QuoridorController` : il instancie `PartieQuoridor` ou `PartiePacman` selon `Parametres.estModePacMan()`. Le reste du code ne manipule que le type `Partie`.

## Le plateau vu comme un graphe

Le plateau est représenté par un `Graphe` : chaque case est un `Sommet` numéroté, et chaque passage libre entre deux cases voisines est une arête.\
`Graphe.creerGrille(taille)` construit la grille complète, ce qui rend la taille 9x9 ou 11x11 paramétrable.\
Poser un mur revient à supprimer les arêtes qu'il coupe.

![Graphe](https://i.ibb.co/3m8BW3nS/Capture-d-cran-2026-11-22-145105.png)

Ce choix répond à plusieurs fonctionnalités avec le même code :

- **C4 niveau 2** : un pion ne franchit pas un mur, car l'arête n'existe plus.
- **C3 niveau 3** : avant d'accepter un mur, on vérifie avec `existeChemin` que chaque joueur peut encore atteindre une case de victoire.
- **E3 niveau 3 et E2 niveau 3** : `plusCourtChemin` sert à l'ordinateur pour avancer au plus vite ou pour choisir le mur qui rallonge le plus le chemin de l'adversaire.

Chaque joueur garde la liste de ses cases de victoire (`m_sommets_de_victoire`). La même classe fonctionne donc à 2 et à 4 joueurs : seul le bord d'arrivée change.

## Limites et évolutions prévues

Le modèle couvre les fonctionnalités prévues, mais plusieurs points restent à compléter d'ici le rendu 2.

- **Écrans manquants** : l'écran de placement du mode Pacman (G2) et l'écran de fin de partie (G4) ne figurent pas encore dans le package `view`.
- **Tour de l'ordinateur** : il reste à décider qui appelle `JoueurOrdinateur.jouer()`. Une piste : le contrôleur le déclenche après `joueurActifChange`, avec un court délai pour que le joueur humain voie le coup joué (G3).
- **Nouvelles stratégies** : ajouter des classes pour aller vers l'avant, suivre le plus court chemin, reproduire le choix du joueur humain et bloquer l'adversaire (niveaux 2 et 3 de E1, E2, E3).
- **Mode Pacman** : le placement des 6 murs (fixe, aléatoire ou manuel, F1) et le déplacement des fantômes (F3) devront être détaillés dans `PartiePacman`.
- **Accesseurs** : `Joueur` devra exposer ses compteurs (murs posés et restants, déplacements) pour l'affichage de l'écran principal.
