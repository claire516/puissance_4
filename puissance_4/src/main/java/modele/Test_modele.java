/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;
import MainConsole.Puissance_4;


/**
 *
 * @author jml44
 */
public class Test_modele {
    
    
public static void main(String[] args) {

    PlateauDeJeu plateau = new PlateauDeJeu();

    Joueur alice = new Joueur("Alice", "rouge");
    Joueur bob = new Joueur("Bob", "jaune");

    // Afficher le plateau vide
    Puissance_4.afficherPlateau(plateau);

    // Placer le jeton rouge
    int ligne = plateau.trouverLigneDisponible(0);
    plateau.getCellule(ligne, 0).placerJeton(alice.retirerJetonReserve());

    // Placer le jeton jaune
    ligne = plateau.trouverLigneDisponible(0);
    plateau.getCellule(ligne, 0).placerJeton(bob.retirerJetonReserve());

    // Afficher le plateau après les deux poses
    Puissance_4.afficherPlateau(plateau);
    }

}    
    