package view;

import model.PuzzleModel;
import utils.EcouteurModele;
import controllers.ControllerPuzzle;

import javax.swing.*;
import java.awt.*;

public class ViewGraphique extends JFrame implements EcouteurModele {

    private PuzzleModel modele;
    private JButton[][] boutons;
    private JLabel labelCoups;

    public ViewGraphique(PuzzleModel modele) {

        this.modele = modele;

        // la vue écoute le modèle
        modele.ajoutEcouteur(this);

        int lignes = modele.getLignes();
        int colonnes = modele.getColonnes();

        boutons = new JButton[lignes][colonnes];

        setTitle("Jeu du Taquin");
        setSize(400,450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelGrille = new JPanel();
        panelGrille.setLayout(new GridLayout(lignes, colonnes));

        ControllerPuzzle controller = new ControllerPuzzle(modele);

        for(int i = 0; i < lignes; i++){
            for(int j = 0; j < colonnes; j++){

                JButton bouton = new JButton();
                bouton.setFont(new Font("Arial", Font.BOLD, 50));
				//permet d’attacher une chaîne de caractères au bouton et sera récupérée quand le bouton est cliqué
                bouton.setActionCommand(i + "," + j);
                // connecter le bouton au controller(Appel à actionPerformed)
                bouton.addActionListener(controller);
                
                boutons[i][j] = bouton;

                panelGrille.add(bouton);
            }
        }

        add(panelGrille, BorderLayout.CENTER);

        JPanel panelBas = new JPanel();

        labelCoups = new JLabel("Coups : 0");

        JButton restart = new JButton("Mélanger");
        restart.setActionCommand("restart");
        restart.addActionListener(controller);

        panelBas.add(labelCoups);
        panelBas.add(restart);

        add(panelBas, BorderLayout.SOUTH);

        addKeyListener(controller);
        setFocusable(true);

        afficherGrille();

        setVisible(true);
    }

    @Override
    public void modeleMisAJour(Object source) {

        afficherGrille();

        if(modele.estResolu()){
            JOptionPane.showMessageDialog(this,
                    "Bravo ! Puzzle résolu en " + modele.getNbCoups() + " coups !");
        }
    }

    private void afficherGrille(){

        for(int i = 0; i < modele.getLignes(); i++){
            for(int j = 0; j < modele.getColonnes(); j++){

                int valeur = modele.getValeur(i,j);

                if(valeur == 0){                                          
                    boutons[i][j].setText("");
                    boutons[i][j].setBackground(Color.LIGHT_GRAY);
                }
                else{
                    boutons[i][j].setText(String.valueOf(valeur));
                    boutons[i][j].setBackground(Color.WHITE);
                }
            }
        }

        labelCoups.setText("Coups : " + modele.getNbCoups());
    }
}                                    
