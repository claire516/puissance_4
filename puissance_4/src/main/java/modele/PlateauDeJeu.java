/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

/**
 *
 * @author jml44
 */
public class PlateauDeJeu {
    public static final int NB_LIGNES = 6;
    public static final int NB_COLONNES = 7;

    private CelluleDeGrille[][] cellules;

    public PlateauDeJeu() {
        cellules = new CelluleDeGrille[NB_LIGNES][NB_COLONNES];

        for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
            for (int colonne = 0; colonne < NB_COLONNES; colonne++) {
                cellules[ligne][colonne] = new CelluleDeGrille();
            }
        }
    }

    public boolean estDansPlateau(int ligne, int colonne) {
        return ligne >= 0 && ligne < NB_LIGNES
                && colonne >= 0 && colonne < NB_COLONNES;
    }

    public CelluleDeGrille getCellule(int ligne, int colonne) {
        if (estDansPlateau(ligne, colonne)) {
            return cellules[ligne][colonne];
        }
        return null;
    }

    public int trouverLigneDisponible(int colonne) {
        if (colonne < 0 || colonne >= NB_COLONNES) {
            return -1;
        }

        for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
            if (!cellules[ligne][colonne].estOccupee()) {
                return ligne;
            }
        }

        return -1;
    }
    
    
public boolean aAlignement(String couleur) {

    int[][] directions = {{0, 1},{1, 0},{1, 1},{1, -1}};

    for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
        for (int colonne = 0; colonne < NB_COLONNES; colonne++) {

            CelluleDeGrille cellule = cellules[ligne][colonne];

            if (cellule.estOccupee() && cellule.getJeton().getCouleur().equals(couleur)) {

                for (int[] direction : directions) {

                    int compteur = 1;

                    int dl = direction[0];
                    int dc = direction[1];

                    int l = ligne + dl;
                    int c = colonne + dc;

                    while (estDansPlateau(l, c)&& cellules[l][c].estOccupee()&& cellules[l][c].getJeton().getCouleur().equals(couleur)) {

                        compteur++;
                        l += dl;
                        c += dc;
                    }

                    if (compteur >= 4) {
                        return true;
                    }
                }
            }
        }
    }

    return false;
    }

}
