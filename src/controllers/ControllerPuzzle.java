package controllers;

import java.awt.event.*;
import model.PuzzleModel;

public class ControllerPuzzle implements KeyListener, ActionListener {

    private PuzzleModel modele;

    public ControllerPuzzle(PuzzleModel modele){
        this.modele = modele;
    }

    // -------------------------
    // CLAVIER
    // -------------------------
    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        int[] posVide = trouverCaseVide();
        int l = posVide[0];
        int c = posVide[1];

        if(key == KeyEvent.VK_H || key == KeyEvent.VK_UP){
            modele.deplacer(l+1, c);
        }

        if(key == KeyEvent.VK_B || key == KeyEvent.VK_DOWN){
            modele.deplacer(l-1, c);
        }

        if(key == KeyEvent.VK_G || key == KeyEvent.VK_LEFT){
            modele.deplacer(l, c+1);
        }

        if(key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT){
            modele.deplacer(l, c-1);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}



    // -------------------------
    // BOUTONS
    // -------------------------
    @Override
    public void actionPerformed(ActionEvent e){

        String cmd = e.getActionCommand();

        // bouton mélanger
        if(cmd.equals("restart")){
            modele.melanger();
            modele.resetNbCoups();
            return;
        }

        // bouton de la grille
        String[] pos = cmd.split(",");

        int l = Integer.parseInt(pos[0]);
        int c = Integer.parseInt(pos[1]);

        modele.deplacer(l,c);
    }



    // -------------------------
    // utilitaire
    // -------------------------
    private int[] trouverCaseVide(){

        for(int i = 0; i < modele.getLignes(); i++){
            for(int j = 0; j < modele.getColonnes(); j++){

                if(modele.getValeur(i,j) == 0){
                    return new int[]{i,j};
                }
            }
        }

        return null;
    }
}
