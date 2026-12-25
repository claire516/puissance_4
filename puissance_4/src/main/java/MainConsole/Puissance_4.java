/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package MainConsole;
import modele.*;

/**
 *
 * @author jml44
 */
public class Puissance_4 {
    
    
public static void afficherPlateau(PlateauDeJeu plateau) {

    for (int ligne = 5; ligne >= 0; ligne--) {

        System.out.print((ligne + 1) + " | ");

        for (int colonne = 0; colonne < 7; colonne++) {

            CelluleDeGrille cellule =
                    plateau.getCellule(ligne, colonne);

            if (cellule.estOccupee()) {
                if (cellule.getJeton().getCouleur().equals("rouge")) {
                    System.out.print("R   ");
                } else {
                    System.out.print("J   ");
                }
            } else {
                System.out.print(".   ");
            }
        }

        System.out.println();
    }

    System.out.println("    1   2   3   4   5   6   7");
}


    
public static void main(String[] args) {

    java.util.Scanner clavier =new java.util.Scanner(System.in);

    System.out.println("=== SUPER PUISSANCE 4 ===");

    System.out.print("Nom du joueur rouge : ");
    String nomRouge = clavier.nextLine();

    System.out.print("Nom du joueur jaune : ");
    String nomJaune = clavier.nextLine();

    Partie partie = new Partie(nomRouge,nomJaune,new java.util.Random());

    while (partie.getEtat().equals("en cours")) {

        afficherPlateau(partie.getPlateau());

        Joueur joueur = partie.getJoueurCourant();

        System.out.println();
        System.out.println("Au tour de " + joueur.getNom()
                + " (" + joueur.getCouleur() + ")");

        System.out.println("Jetons disponibles : "+ joueur.getNombreJetons());

        System.out.print("Choisissez une colonne (1 a 7) : ");

        String saisie = clavier.nextLine();

        int colonne;

        try {
            colonne = Integer.parseInt(saisie);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : saisissez un nombre !");
            continue;
        }

        if (colonne < 1 || colonne > 7) {
            System.out.println("Colonne invalide !");
            continue;
        }

        boolean resultat = partie.poserJeton(colonne - 1);

        if (!resultat) {
            System.out.println("Coup impossible, recommencez !");
        }
    }

    // Afficher le plateau final
    afficherPlateau(partie.getPlateau());

    System.out.println();

    if (partie.getEtat().equals("victoire")) {

        System.out.println("VICTOIRE de "
                + partie.getGagnant().getNom()
                + " (" + partie.getGagnant().getCouleur() + ") !");

    } 
    else {

        System.out.println("MATCH NUL !");
    }

    clavier.close();
    }

    Partie partie = new Partie("Alice","Bob",new java.util.Random(0));
}

