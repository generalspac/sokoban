import javax.swing.*;

public class Main implements Runnable {

    public void run() {

        try {
            // Création du jeu
            Jeu jeu = new Jeu();

            // Charger le premier niveau
            if (!jeu.prochainNiveau()) {
                System.out.println("Aucun niveau disponible.");
                return;
            }

            // Création de la fenêtre
            JFrame frame = new JFrame("Sokoban");

            // Ajout du composant graphique
            NiveauGraphique vue = new NiveauGraphique(jeu);
            frame.add(vue);

            // Fermer l'application quand on clique sur la croix
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Ajuste automatiquement la taille à getPreferredSize()
            frame.pack();

            frame.setLocationRelativeTo(null); // centre la fenêtre
            frame.setVisible(true);

        } catch (Exception e) {
            System.out.println("Erreur lors du lancement du jeu");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // IMPORTANT : Swing doit être lancé dans le thread graphique
        SwingUtilities.invokeLater(new Main());
    }
}