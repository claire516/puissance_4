/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author jml44
 */
public class Partie {
    private Joueur[] joueurs;
    private PlateauDeJeu plateau;
    private Joueur joueurCourant;
    private Joueur gagnant;
    private String etat;

    public Partie(String nomRouge, String nomJaune, Random hasard) {

        joueurs = new Joueur[2];

        joueurs[0] = new Joueur(nomRouge, "rouge");
        joueurs[1] = new Joueur(nomJaune, "jaune");

        plateau = new PlateauDeJeu();

        if (hasard.nextBoolean()) {
            joueurCourant = joueurs[0];
        } 
        else {
            joueurCourant = joueurs[1];
        }

        gagnant = null;
        etat = "en cours";
        
    }

    public PlateauDeJeu getPlateau() {
        return plateau;
    }

    public Joueur getJoueurCourant() {
        return joueurCourant;
    }

    public Joueur getJoueur(String couleur) {

        for (Joueur joueur : joueurs) {
            if (joueur.getCouleur().equals(couleur)) {
                return joueur;
            }
        }

        return null;
    }

    public String getEtat() {
        return etat;
    }

    public Joueur getGagnant() {
        return gagnant;
    }

    public boolean poserJeton(int colonne) {

        // Vérifier que la partie est en cours
        if (!etat.equals("en cours")) {
            return false;
        }

        // Vérifier les limites de la colonne
        if (colonne < 0 || colonne >= PlateauDeJeu.NB_COLONNES) {
            return false;
        }

        // Vérifier la réserve
        if (joueurCourant.getNombreJetons() <= 0) {
            return false;
        }

        // Chercher une ligne disponible
        int ligne = plateau.trouverLigneDisponible(colonne);

        if (ligne == -1) {
            return false;
        }

        // Retirer un jeton de la réserve
        Jeton jeton = joueurCourant.retirerJetonReserve();

        // Placer le jeton sur le plateau
        plateau.getCellule(ligne, colonne).placerJeton(jeton);

        // Terminer le tour
        terminerTour();

        return true;
    }

    private boolean peutJouer(Joueur joueur) {

        // Le joueur doit avoir au moins un jeton
        if (joueur.getNombreJetons() <= 0) {
            return false;
        }

        // Vérifier si une colonne possède encore une place
        for (int colonne = 0;
             colonne < PlateauDeJeu.NB_COLONNES;
             colonne++) {

            if (plateau.trouverLigneDisponible(colonne) != -1) {
                return true;
            }
        }

        return false;
    }

    private void terminerTour() {

        boolean rougeAligne =
                plateau.aAlignement("rouge");

        boolean jauneAligne =
                plateau.aAlignement("jaune");

        // Les deux couleurs sont alignées :
        // le joueur qui vient de jouer perd.
        if (rougeAligne && jauneAligne) {

            if (joueurCourant.getCouleur().equals("rouge")) {
                gagnant = joueurs[1];
            } else {
                gagnant = joueurs[0];
            }

            etat = "victoire";
            return;
        }

        // Une seule couleur est alignée
        if (rougeAligne || jauneAligne) {

            if (rougeAligne) {
                gagnant = joueurs[0];
            } else {
                gagnant = joueurs[1];
            }

            etat = "victoire";
            return;
        }

        // Passer au joueur suivant
        if (joueurCourant == joueurs[0]) {
            joueurCourant = joueurs[1];
        } else {
            joueurCourant = joueurs[0];
        }

        // Vérifier si le joueur suivant peut jouer
        if (!peutJouer(joueurCourant)) {
            etat = "nulle";
        }
    }
}
