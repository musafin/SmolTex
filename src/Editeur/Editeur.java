package Editeur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.apache.batik.swing.JSVGCanvas;
import java.io.File;

import Equation.Equation;
//import org.apache.batik.swing.JSVGCanvas;

public class Editeur extends JFrame {
    private JTextArea zoneTexte;
    private JButton boutonRendu; 
    private JButton boutonEnregistrer; //ouvre explorateur de fichiers et enregistre le texte dans un .tex
    private JButton boutonDoc; //ouvre un PDF ou un lien web (genre Desktop.getDesktop().browse(...) )
    //private JButton Ouvrir;  // ouvre explorateur de fichiers et permet de selectionner un .tex
    //private JLabel affichageSVG;
    public ImageIcon exemple;
    private JSVGCanvas svgCanvas;
    
    public Editeur() {
        //mise en page, ajout composants, listeners ...
        //affichageSVG.setIcon() ?
        // Configuration de la fenêtre principale
        setTitle("Éditeur LaTeX");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centre la fenêtre
        setLayout(new BorderLayout());

        //Exemple d'image de rendu
        exemple = new ImageIcon("exempleSVG.png");

        JPanel panelEditeur = new JPanel();
        panelEditeur.setLayout(new GridLayout(1,2));
        // Zone de texte (pour écrire du pseudo-LaTeX)
        zoneTexte = new JTextArea();
        zoneTexte.setText("Code LateX");
        JScrollPane scrollPane = new JScrollPane(zoneTexte);
        // Zone pour afficher l'image

          //En cours: Panneau SVG
        //svgCanvas = new JSVGCanvas();
        //svgCanvas.setURI("C:\\Users\\lnafl\\Projet Long Java\\papillon.svg");
          
        svgCanvas = new JSVGCanvas();
        panelEditeur.add(scrollPane);
        panelEditeur.add(svgCanvas);

        // Les boutons
        JPanel panneauBoutons = new JPanel();
        panneauBoutons.setLayout(new FlowLayout(FlowLayout.LEADING,0,0));

        boutonRendu = new JButton("Rafraîchir");
        boutonRendu.setPreferredSize(new Dimension(100,40));
        boutonRendu.setBackground(Color.WHITE);
        boutonRendu.setFocusable(false);
        boutonRendu.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        boutonEnregistrer = new JButton("Enregistrer");
        boutonEnregistrer.setPreferredSize(new Dimension(100,40));
        boutonEnregistrer.setBackground(new Color(50,150,0));
        boutonEnregistrer.setFocusable(false);
        boutonEnregistrer.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        boutonDoc = new JButton("Documentation");
        boutonDoc.setPreferredSize(new Dimension(100,40));
        boutonDoc.setBackground(new Color(200,0,80));
        boutonDoc.setFocusable(false);
        boutonDoc.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        panneauBoutons.add(boutonRendu);
        panneauBoutons.add(boutonEnregistrer);
        panneauBoutons.add(boutonDoc);
        add(panneauBoutons, BorderLayout.NORTH);
        add(panelEditeur, BorderLayout.CENTER);

        // Actions de test pour les boutons
        boutonRendu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rafraichirRendu();
            }
        });

        boutonEnregistrer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Action de sauvegarde à faire plus tard
                JOptionPane.showMessageDialog(null, "Fonction d'enregistrement à venir !");
                   // En cours : sauvegarde dans un explorateur de fichiers;
                //JFileChooser chooser = new JFileChooser();
                //chooser.setCurrentDirectory(new java.io.File("."));
                //chooser.setDialogTitle("Choix du directory");
                //chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

                //if (fileChooser.showSaveDialog("Enregistrer le fichier ?") == JFileChooser.APPROVE_OPTION) {
                //    File file = fileChooser.getSelectedFile();
                //}

            }
        });

        boutonDoc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    File pdfFile = new File("src/ressources/doc/DocumentationLatex.pdf"); // chemin relatif ou absolu
                    if (pdfFile.exists()) {
                        if (Desktop.isDesktopSupported()) {
                            Desktop.getDesktop().open(pdfFile);
                        } else {
                            JOptionPane.showMessageDialog(null, "Desktop non supporté !");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Fichier PDF introuvable.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Erreur lors de l'ouverture du PDF : " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        });
     }   
       
       private void rafraichirRendu() {
    String texte = zoneTexte.getText().trim();
    System.out.println("Texte saisi: " + texte);

    try {
        // Étape 1 : Parser
        Parseur.Parseur parseur = new Parseur.Parseur(texte);
        Equation eq = parseur.getEquation();

        // Étape 2 : Rendu SVG
        SVG.SVG svg = eq.render();

        // Étape 3 : Sauvegarde dans un fichier SVG
        String nomFichier = "apercu.svg";
        svg.write(nomFichier);

        // Étape 4 : Affichage avec JSVGCanvas
        File fichier = new File(nomFichier);
        if (fichier.exists()) {
            svgCanvas.setURI(fichier.toURI().toString());
        } else {
            JOptionPane.showMessageDialog(this, "Fichier SVG introuvable.");
        }

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erreur lors du rendu : " + ex.getMessage());
        ex.printStackTrace();
    }
}
       
      
       
    
    
}
