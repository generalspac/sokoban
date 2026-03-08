import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

enum Direction {
    HAUT,
    BAS,
    GAUCHE,
    DROITE
}

enum Case {
    POUSSEUR,
    LIBRE,
    MUR,
    CAISSE,
    BUT,
    POUSSEURSURBUT,
    CAISSESURBUT
}

class NiveauGraphique extends JPanel implements KeyListener {

    private final Jeu jeu;

    private final int taille_pixel = 48;

    private final Image but;
    private final Image caisse_sur_but;
    private final Image mur;
    private final Image pousseur;
    //private final Image pousseur_sur_but;
    private final Image caisse;
    private final Image sol;

    public NiveauGraphique(Jeu jeu) {
        this.jeu = jeu;

        // chargement d'images
        but = new ImageIcon("res/Images/But.png").getImage();
        caisse_sur_but = new ImageIcon("res/Images/Caisse_sur_but.png").getImage();
        caisse = new ImageIcon("res/Images/Caisse.png").getImage();
        mur = new ImageIcon("res/Images/Mur.png").getImage();
        pousseur = new ImageIcon("res/Images/Pousseur.png").getImage();
        sol = new ImageIcon("res/Images/Sol.png").getImage();

        setBackground(Color.BLACK);
        //pourle clavier
        setFocusable(true);
        addKeyListener(this);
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

                char c = niveauCourant.recupererFormat()[i][k];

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
                        g.drawImage(pousseur, x, y, taille_pixel, taille_pixel, null);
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

    //partie pour les deplacement
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> deplacement(Direction.GAUCHE);
            case KeyEvent.VK_RIGHT -> deplacement(Direction.DROITE);
            case KeyEvent.VK_UP -> deplacement(Direction.HAUT);
            case KeyEvent.VK_DOWN -> deplacement(Direction.BAS);
        }
        repaint(); //redessiner
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    //fonctions de deplacement
    //fonction qui prend le pousseur et le met sur la case suivante pour savoir il y'aura quoi sur cette case
    //en gros elle renvoie la valeur de la case suivante
    private Case depl(Case c) {
        if (c == Case.LIBRE) return Case.POUSSEUR;
        if (c == Case.MUR) return Case.MUR;
        else if (c == Case.BUT) return Case.POUSSEURSURBUT;
        else if (c == Case.CAISSE) return Case.CAISSE;
        else if (c == Case.CAISSESURBUT) return Case.CAISSESURBUT;
        else {
            System.out.println("aucun deplacement trouver pour : " + c);
            return null;
        }
    }

    //pour le deplacement de la caisse
    private Case deplCaisse(Case c){
        if(c == Case.LIBRE) return Case.CAISSE;
        else if(c == Case.BUT) return Case.CAISSESURBUT;
        else if(c == Case.MUR) return Case.MUR;
        else if(c == Case.CAISSE) return Case.CAISSE;
        else if(c == Case.CAISSESURBUT) return Case.CAISSESURBUT;
        else{
            System.out.println("aucun deplacement caisse trouver pour : " + c);
            return null;
            }
    }

    //a partir d'un caractere , permet de matcher avec le type de case
    private Case matchCaractereValeurCase(char c) {
        switch (c) {
            case ' ': return Case.LIBRE;
            case '@': return Case.POUSSEUR;
            case '+': return Case.POUSSEURSURBUT;
            case '#': return Case.MUR;
            case '$': return Case.CAISSE;
            case '*': return Case.CAISSESURBUT;
            case '.': return Case.BUT;
            default:
                System.out.println("UNKNOWN CARACTER IN MATCHING " + c);
                return null;
        }
    }

    private char matchCaseCaractere(Case c) {
        switch (c) {
            case LIBRE: return ' ';
            case POUSSEUR: return '@';
            case POUSSEURSURBUT: return '+';
            case MUR: return '#';
            case CAISSE: return '$';
            case CAISSESURBUT: return '*';
            case BUT: return '.';
            default:
                System.out.println("UNKNOWN CASE IN MATCHING " + c);
                return '\0';
        }
    }

    //fonction qui prend la matrice du niveauCourant,la direction et les coordonnées
    //d'une case , et retourne la valeur de la case suivante selon la direction
    private Case valeurCaseDirection(char[][] format, Direction d, int i, int j) {
        switch (d) {
            case HAUT:
                return matchCaractereValeurCase(format[i - 1][j]);
            case BAS:
                return matchCaractereValeurCase(format[i + 1][j]);
            case GAUCHE:
                return matchCaractereValeurCase(format[i][j - 1]);
            case DROITE:
                return matchCaractereValeurCase(format[i][j + 1]);
            default:
                System.out.println("Direction inconnue (fonction valeurCase)");
                return null;
        }
    }

    //coordonnées de la case suivante selon la direction
    private Couple coordonneesCaseDirection(Direction d, int i, int j) {
        switch (d) {
            case HAUT:
                return new Couple(i - 1, j);
            case BAS:
                return new Couple(i + 1, j);
            case GAUCHE:
                return new Couple(i, j - 1);
            case DROITE:
                return new Couple(i, j + 1);
            default:
                System.out.println("Direction inconnue (fonction coordonneesCaseDirection)");
                return null;
        }
    }

    //modifie une case dans le format(mise à jour du format)
    private void MajFormat(char[][] format, Case valeurCase, int i, int j) {
        format[i][j] = matchCaseCaractere(valeurCase);
    }

    private void deplacement(Direction d) {
        Case caseSuivante;
        Case nouvelValeurCaseSuivante;
        Case nouvelValeurCaseJoueur;
        Couple coordonnesCaseSuivante;

        //recuperer la position du joueur
        Niveau niveauCourant = jeu.niveau();
        char[][] format = niveauCourant.recupererFormat();
        Couple c = niveauCourant.positionJoueur(); //les coordonnees du joueur
        Case valeurCaseJoueur = matchCaractereValeurCase(format[c.getX()][c.getY()]); //case du joueur
        //la case du joueur sera soit POUSSEUR OU POUSSEURSURBUT

        switch (valeurCaseJoueur) {

            case POUSSEUR:
                coordonnesCaseSuivante = coordonneesCaseDirection(d, c.getX(), c.getY());
                caseSuivante = valeurCaseDirection(format, d, c.getX(), c.getY());
                nouvelValeurCaseSuivante = depl(caseSuivante);

                if (caseSuivante == Case.CAISSE || caseSuivante == Case.CAISSESURBUT) {
                    Couple coordooneesCaseApres = coordonneesCaseDirection(d,
                            coordonnesCaseSuivante.getX(),
                            coordonnesCaseSuivante.getY()
                    );

                    Case caseApres = valeurCaseDirection(format,d,
                            coordonnesCaseSuivante.getX(),
                            coordonnesCaseSuivante.getY()
                    );

                    if (caseApres != Case.MUR && caseApres != Case.CAISSE && caseApres != Case.CAISSESURBUT) {
                        Case nouvelValeurCaseApres = deplCaisse(caseApres);
                        MajFormat(format, nouvelValeurCaseApres, coordooneesCaseApres.getX(), coordooneesCaseApres.getY());

                        if(caseSuivante == Case.CAISSESURBUT){
                            MajFormat(format, Case.POUSSEURSURBUT, coordonnesCaseSuivante.getX(), coordonnesCaseSuivante.getY());
                        } else {
                            MajFormat(format, Case.POUSSEUR, coordonnesCaseSuivante.getX(), coordonnesCaseSuivante.getY());
                        }

                        MajFormat(format, Case.LIBRE, c.getX(), c.getY());
                    }
                } else if (nouvelValeurCaseSuivante != Case.MUR) {
                    MajFormat(format, nouvelValeurCaseSuivante, coordonnesCaseSuivante.getX(), coordonnesCaseSuivante.getY());
                    MajFormat(format, Case.LIBRE, c.getX(), c.getY());
                }
                break;

            case POUSSEURSURBUT:
                coordonnesCaseSuivante = coordonneesCaseDirection(d, c.getX(), c.getY());
                caseSuivante = valeurCaseDirection(format, d, c.getX(), c.getY());

                if (caseSuivante == Case.CAISSE || caseSuivante == Case.CAISSESURBUT) {
                    Couple coordooneesCaseApres = coordonneesCaseDirection(d,coordonnesCaseSuivante.getX(),
                    coordonnesCaseSuivante.getY()
                    );

                    Case caseApres = valeurCaseDirection(format,d,
                            coordonnesCaseSuivante.getX(),
                            coordonnesCaseSuivante.getY()
                    );

                    if (caseApres != Case.MUR && caseApres != Case.CAISSE && caseApres != Case.CAISSESURBUT) {
                        Case nouvelValeurCaseApres = deplCaisse(caseApres);
                        MajFormat(format, nouvelValeurCaseApres, coordooneesCaseApres.getX(), coordooneesCaseApres.getY());

                        if(caseSuivante == Case.CAISSESURBUT){
                            MajFormat(format, Case.POUSSEURSURBUT, coordonnesCaseSuivante.getX(), coordonnesCaseSuivante.getY());
                        } else {
                            MajFormat(format, Case.POUSSEUR, coordonnesCaseSuivante.getX(), coordonnesCaseSuivante.getY());
                        }

                        MajFormat(format, Case.BUT, c.getX(), c.getY());
                    }
                } else {
                    nouvelValeurCaseSuivante = depl(caseSuivante);

                    if (nouvelValeurCaseSuivante != Case.MUR) {
                        MajFormat(format, nouvelValeurCaseSuivante, coordonnesCaseSuivante.getX(), coordonnesCaseSuivante.getY());
                        MajFormat(format, Case.BUT, c.getX(), c.getY());
                    }
                }
                break;
            default:
                break;
        }

        niveauCourant.modifierFormat(format); //je modifie le format
    }
}