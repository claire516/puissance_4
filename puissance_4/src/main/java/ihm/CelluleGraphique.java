/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ihm;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Dimension;
import modele.CelluleDeGrille;

/**
 *
 * @author jml44
 */
public class CelluleGraphique extends JButton {    
    
    
    private CelluleDeGrille cellule;

    public CelluleGraphique(CelluleDeGrille cellule) {
        this.cellule = cellule;

        setPreferredSize(new Dimension(55, 55));
        setBackground(Color.WHITE);
        setOpaque(true);
        setFocusPainted(false);
        setBorderPainted(false);

        actualiserIcone();
    }

    public void actualiserIcone() {

        if (!cellule.estOccupee()) {
            setText("");
            setBackground(Color.WHITE);
        } else {

            String couleur = cellule.getJeton().getCouleur();

            setText("●");
            setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 38));

            if (couleur.equals("rouge")) {
                setForeground(Color.RED);
            } else {
                setForeground(Color.YELLOW);
            }

            setBackground(new Color(35, 85, 160));
        }
    }
}
