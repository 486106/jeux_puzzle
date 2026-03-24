package model;

import java.util.Random;
import utils.AbstractModeleEcoutable;

public class PuzzleModel extends AbstractModeleEcoutable {
    private int[][] grille;      
    private int lignes;
    private int colonnes;
    private int nbCoups;
    private static final int CASE_VIDE = 0; 
    private long tempsDebut;
    private long tempsFin;
    
    public PuzzleModel(int lignes, int colonnes) {
        this.lignes = lignes;
        this.colonnes = colonnes;
        this.grille = new int[lignes][colonnes];
        this.nbCoups = 0;

        int valeur = 1;
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (i == lignes - 1 && j == colonnes - 1) {
                    grille[i][j] = CASE_VIDE; 
                } else {
                    grille[i][j] = valeur++;
                }
            }
        }
    }
    
    public PuzzleModel() {
        this(4, 4);
    }
    
    /**
     * Déplace la pièce à la position (l, c) si possible (pour le joueur)
     * @param l ligne de la pièce à déplacer
     * @param c colonne de la pièce à déplacer
     * @return true si déplacement effectué, false sinon
     */
    public boolean deplacer(int l, int c) {
        if (!estDeplacable(l, c)) {
            return false;
        }
        
        int[] posVide = trouverPositionVide();
        int lVide = posVide[0];
        int cVide = posVide[1];
        
        // Échanger les valeurs
        grille[lVide][cVide] = grille[l][c];
        grille[l][c] = CASE_VIDE;
        
        nbCoups++;
        
        return true;
    }
    
    /**
     * Vérifie si la pièce à (l, c) est déplaçable
     */
    public void gauche() 
    {
        int[] posVide = trouverPositionVide();
        int l = posVide[0];
        int c = posVide[1];

        if (c < colonnes - 1) {
            deplacer(l, c + 1);
        }
    }

    public void droite() {
        int[] posVide = trouverPositionVide();
        int l = posVide[0];
        int c = posVide[1];

        if (c > 0) {
            deplacer(l, c - 1);
        }
    }

    public void haut() {
        int[] posVide = trouverPositionVide();
        int l = posVide[0];
        int c = posVide[1];

        if (l < lignes - 1) {
            deplacer(l + 1, c);
        }
    }

    public void bas() {
        int[] posVide = trouverPositionVide();
        int l = posVide[0];
        int c = posVide[1];

        if (l > 0) {
            deplacer(l - 1, c);
        }
    }


    public void deplacerGauche() { gauche(); fireChangement(); }
    public void deplacerDroite() { droite(); fireChangement(); }
    public void deplacerHaut()   { haut();   fireChangement(); }
    public void deplacerBas()    { bas();    fireChangement(); }

    public void melanger() 
    {
        Random rand = new Random();

        int nbMelanges = lignes * colonnes * 20;

        for (int i = 0; i < nbMelanges; i++) {

            int direction = rand.nextInt(4);

            switch (direction) {

                case 0:
                    gauche();
                    break;

                case 1:
                    droite();
                    break;

                case 2:
                    haut();
                    break;

                case 3:
                    bas();
                    break;
            }
        }
        nbCoups = 0;
        this.tempsDebut = System.currentTimeMillis();
        fireChangement();
    }
    
    public boolean estDeplacable(int l, int c) {
        if (l < 0 || l >= lignes || c < 0 || c >= colonnes) {
            return false;
        }
        
        int[] posVide = trouverPositionVide();
        int lVide = posVide[0];
        int cVide = posVide[1];
        
        // Vérifier si la case est adjacente à la case vide
        return (Math.abs(l - lVide) + Math.abs(c - cVide)) == 1;
    }
    
    /**
     * Vérifie si le puzzle est résolu
     */
    public boolean estResolu() {
        int valeurAttendue = 1;
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (i == lignes - 1 && j == colonnes - 1) {
                    return grille[i][j] == CASE_VIDE;
                }
                if (grille[i][j] != valeurAttendue) {
                    return false;
                }
                valeurAttendue++;
            }
        }
        return true;
    }

    public long getTempsEcoule() {
        if (estResolu()) {
            return (System.currentTimeMillis() - tempsDebut) / 1000; 
        }
        return (System.currentTimeMillis() - tempsDebut) / 1000;
    }
    
    public int[] trouverPositionVide() {
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (grille[i][j] == CASE_VIDE) {
                    return new int[]{i, j};
                }
            }
        }
        return null; // Normalement jamais
    }
    

    public int getValeur(int l, int c) {
        if (l >= 0 && l < lignes && c >= 0 && c < colonnes) {
            return grille[l][c];
        }
        return -1;
    }
    
    public int getLignes() {
        return lignes;
    }
    
    public int getColonnes() {
        return colonnes;
    }
    
    public int getNbCoups() {
        return nbCoups;
    }
    
    public void resetNbCoups() {
        this.nbCoups = 0;
        fireChangement();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (grille[i][j] == CASE_VIDE) {
                    sb.append("   ");
                } else {
                    sb.append(String.format("%2d ", grille[i][j]));
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

}

