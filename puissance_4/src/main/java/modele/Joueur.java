/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import java.util.ArrayList;

/**
 *
 * @author jml44
 */
public class Joueur {
    // Attributs
    private String nom;
    private String couleur;
    private ArrayList<Jeton> reserve;

    public Joueur(String nom, String couleur) {
        this.nom = nom;
        this.couleur = couleur;

        reserve = new ArrayList<Jeton>();

        for (int i = 0; i < 24; i++) {
            reserve.add(new Jeton(couleur));
        }
    }

    public String getNom() {
        return nom;
    }

    public String getCouleur() {
        return couleur;
    }

    public int getNombreJetons() {
        return reserve.size();
    }

    Jeton retirerJetonReserve() {
        if (!reserve.isEmpty()) {
            return reserve.remove(0);
        }

        return null;
    }
}
