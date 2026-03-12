package controllers;

import java.awt.event.*;
import model.PuzzleModel;

public class ControllerPuzzle extends MouseAdapter implements KeyListener, ActionListener {

    private PuzzleModel modele;

    public ControllerPuzzle(PuzzleModel modele){
        this.modele = modele;
    }

    // Gestion du clavier
    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        for(int i = 0; i < modele.getLignes(); i++){
            for(int j = 0; j < modele.getColonnes(); j++){

                if(modele.estDeplacable(i, j)){

                    if(key == KeyEvent.VK_H || key == KeyEvent.VK_UP){
                        if(i > 0) modele.deplacer(i, j);
                    }

                    if(key == KeyEvent.VK_B || key == KeyEvent.VK_DOWN){
                        if(i < modele.getLignes()) modele.deplacer(i, j);
                    }

                    if(key == KeyEvent.VK_G || key == KeyEvent.VK_LEFT){
                        if(j > 0) modele.deplacer(i, j);
                    }

                    if(key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT){
                        if(j < modele.getColonnes()) modele.deplacer(i, j);
                    }
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    
    // Gestion de la souris 
    @Override
    public void mouseClicked(MouseEvent e){

        int tailleCase = 100;

        int colonne = e.getX() / tailleCase;
        int ligne = e.getY() / tailleCase;

        modele.deplacer(ligne, colonne);
    }



    // gestion d'autre boutons

    @Override
    public void actionPerformed(ActionEvent e){

        String cmd = e.getActionCommand();

        if(cmd.equals("restart")){
            modele.melanger();
            modele.resetNbCoups();
        }
    }
}
