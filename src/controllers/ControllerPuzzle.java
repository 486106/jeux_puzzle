package controllers;

import java.awt.event.*;
import model.PuzzleModel;

public class ControllerPuzzle implements KeyListener, ActionListener {

    private PuzzleModel modele;

    public ControllerPuzzle(PuzzleModel modele){
        this.modele = modele;
    }

    // Gestion du clavier
    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        
        if(key == KeyEvent.VK_H || key == KeyEvent.VK_UP){
			//on déplace la pièce sous la case vide.
            modele.deplacerHaut();
        }

        if(key == KeyEvent.VK_B || key == KeyEvent.VK_DOWN){
			//On déplace la pièce au-dessus de la case vide.
            modele.deplacerBas();
        }

        if(key == KeyEvent.VK_G || key == KeyEvent.VK_LEFT){
			//On déplace la pièce à droite de la case vide
            modele.deplacerDroite();
        }

        if(key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT){
			//On déplace la pièce à gauche de la case vide.
            modele.deplacerGauche();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    // Gestion des boutons
    @Override
    public void actionPerformed(ActionEvent e){

        String cmd = e.getActionCommand();

        // Si la commande est "restart" on mélange le puzzle et on remet les coups à 0
        if(cmd.equals("restart")){
            modele.melanger();
            //modele.resetNbCoups();
            return;
        }

        // bouton d'une case de la grille
        String[] pos = cmd.split(",");

        int l = Integer.parseInt(pos[0]);
        int c = Integer.parseInt(pos[1]);

       boolean aBouge = modele.deplacer(l, c);
        
        if (aBouge) {
            modele.resetNbCoups(); // On utilise cette méthode car elle contient fireChangement()
        }
    }
   
}
