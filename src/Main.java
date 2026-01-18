import Editeur.Editeur;

public class Main {
    public static void main(String[] args) {
            javax.swing.SwingUtilities.invokeLater(() -> {
                new Editeur().setVisible(true);
            });
        }
    }
