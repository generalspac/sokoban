import java.util.*;

class Couple {
    private int x;
    private int y;

    public Couple(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }
}

class Niveau {

    String nom;
    int lignes, colonnes;
    char[][] format;
    Couple c; //qui contient les coordonnées du joueur

    //constructor
    Niveau(int nbLignes, int nbColonnes) {
        this.lignes = nbLignes;
        this.colonnes = nbColonnes;
        format = new char[nbLignes][nbColonnes];
        for (int i = 0; i < nbLignes; i++) {
            Arrays.fill(format[i], ' ');
        }
    }

    //methods
    void fixeNom(String s) {
        this.nom = s;
    }

    void videCase(int i, int j) {
        format[i][j] = ' ';
    }

    void ajouteMur(int i, int j) {
        format[i][j] = '#';
    }

    void ajoutePousseur(int i, int j) {
        if (format[i][j] == '.') format[i][j] = '+';
        else format[i][j] = '@';
    }

    void ajouteCaisse(int i, int j) {
        if (format[i][j] == '.') format[i][j] = '*';
        else format[i][j] = '$';
    }

    void ajouteBut(int i, int j) {
        if (format[i][j] == '@') format[i][j] = '+';
        else if (format[i][j] == '$') format[i][j] = '*';
        else format[i][j] = '.';
    }

    int lignes() {
        return this.lignes;
    }

    int colonnes() {
        return this.colonnes;
    }

    String nom() {
        return this.nom;
    }

    public char[][] recupererFormat() {
        return this.format;
    }

    boolean estVide(int l, int c) {
        return format[l][c] == ' ';
    }

    boolean aMur(int l, int c) {
        return format[l][c] == '#';
    }

    boolean aBut(int l, int c) {
        return format[l][c] == '.' || format[l][c] == '+' || format[l][c] == '*';
    }

    boolean aPousseur(int l, int c) {
        return format[l][c] == '@' || format[l][c] == '+';
    }

    boolean aCaisse(int l, int c) {
        return format[l][c] == '$' || format[l][c] == '*';
    }

    public void modifierFormat(char[][] format) {
        this.format = format;
    }

    public Couple positionJoueur() {
        for (int i = 0; i < this.format.length; i++) {
            for (int j = 0; j < this.format[i].length; j++) {
                if (this.format[i][j] == '@' || this.format[i][j] == '+') {
                    this.c = new Couple(i, j); //c contient la position du joueur
                    return this.c;
                }
            }
        }
        return null;
    }
}