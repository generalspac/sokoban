import java.io.IOException;

class Jeu {

    private final LecteurNiveaux lecteur;
    private Niveau niveauCourant;

    // Le jeu possède son lecteur, et démarre "avant" le premier niveau
    public Jeu() throws IOException {
        this.lecteur = new LecteurNiveaux();
        this.niveauCourant = null;
    }

    // Niveau niveau() : récupérer le niveau en cours
    public Niveau niveau() {
        return niveauCourant;
    }

    // boolean prochainNiveau() : avancer d'un niveau
    public boolean prochainNiveau() {
        Niveau suivant = lecteur.LisProchaiNiveau(); 
        if (suivant == null) {
            return false; // plus de niveau
        }
        niveauCourant = suivant;
        return true;
    }
}