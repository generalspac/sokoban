import javax.swing.*;
import java.awt.*;

class NiveauGraphique extends JPanel {

    private final Jeu jeu;

    private final int taille_pixel = 48;

    private final Image but;
    private final Image caisse_sur_but;
    private final Image mur;
    private final Image pousseur;
    private final Image pousseur_sur_but;
    private final Image caisse;
    private final Image sol;

    public NiveauGraphique(Jeu jeu) {
        this.jeu = jeu;

        // chargement d'images
        but = new ImageIcon("res/Images/But.png").getImage();
        caisse_sur_but = new ImageIcon("res/Images/Caisse_sur_but.png").getImage();
        pousseur_sur_but = new ImageIcon("res/Images/Pousseur_sur_but.png").getImage();
        caisse = new ImageIcon("res/Images/Caisse.png").getImage();
        mur = new ImageIcon("res/Images/Mur.png").getImage();
        pousseur = new ImageIcon("res/Images/Pousseur.png").getImage();
        sol = new ImageIcon("res/Images/Sol.png").getImage();

        setBackground(Color.BLACK);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Niveau niveauCourant = jeu.niveau();
        if (niveauCourant == null) {
            g.drawString("Aucun niveau chargé", 10, 20);
            return;
        }

        for (int i = 0; i < niveauCourant.lignes(); i++) {
            for (int k = 0; k < niveauCourant.colonnes(); k++) {

                int x = k * taille_pixel;
                int y = i * taille_pixel;

                // sol partout
                g.drawImage(sol, x, y, taille_pixel, taille_pixel, null);

                char c = niveauCourant.format[i][k]; 

                switch (c) {
                    case '#':
                        g.drawImage(mur, x, y, taille_pixel, taille_pixel, null);
                        break;
                    case '.':
                        g.drawImage(but, x, y, taille_pixel, taille_pixel, null);
                        break;
                    case '@':
                        g.drawImage(pousseur, x, y, taille_pixel, taille_pixel, null);
                        break;
                    case '$':
                        g.drawImage(caisse, x, y, taille_pixel, taille_pixel, null);
                        break;
                    case '+': // pousseur sur but
                        g.drawImage(but, x, y, taille_pixel, taille_pixel, null);
                        g.drawImage(pousseur_sur_but, x, y, taille_pixel, taille_pixel, null);
                        break;
                    case '*': // caisse sur but
                        g.drawImage(but, x, y, taille_pixel, taille_pixel, null);
                        g.drawImage(caisse_sur_but, x, y, taille_pixel, taille_pixel, null);
                        break;
                    default:
                        break;
                }
            }
        }
    }

    @Override
    public Dimension getPreferredSize() {
        Niveau n = jeu.niveau();
        if (n == null) return new Dimension(400, 300);
        return new Dimension(n.colonnes() * taille_pixel, n.lignes() * taille_pixel);
    }
}