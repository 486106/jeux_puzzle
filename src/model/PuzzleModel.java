package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import utils.AbstractModeleEcoutable;

public class PuzzleModel extends AbstractModeleEcoutable {
    private int[][] grille;        // Tableau 2D pour stocker les valeurs
    private int lignes;
    private int colonnes;
    private int nbCoups;
    private static final int CASE_VIDE = 0; // 0 représente la case vide
    
    public PuzzleModel(int lignes, int colonnes) {
        this.lignes = lignes;
        this.colonnes = colonnes;
        this.grille = new int[lignes][colonnes];
        this.nbCoups = 0;
        
        // Initialiser dans l'ordre (1,2,3,...,15,0 pour la case vide)
        int valeur = 1;
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (i == lignes - 1 && j == colonnes - 1) {
                    grille[i][j] = CASE_VIDE; // Dernière case vide
                } else {
                    grille[i][j] = valeur++;
                }
            }
        }
    }
    
    // Constructeur par défaut 4x4
    public PuzzleModel() {
        this(4, 4);
    }
    
    /**
     * Mélange le puzzle en garantissant que chaque pièce a été déplacée au moins une fois
     */
    public void melanger() {
        Random rand = new Random();
        int nbPieces = (lignes * colonnes) - 1; // Toutes sauf la case vide
        
        // Tableau pour suivre quelles pièces ont été déplacées (indices de 1 à nbPieces)
        boolean[] piecesDeplacees = new boolean[nbPieces + 1]; // +1 pour utiliser les indices naturels
        int compteurPiecesDeplacees = 0;
        int deplacementsEffectues = 0;
        
        // On fait au moins 3 fois le nombre de pièces pour bien mélanger
        int nbDeplacementsMin = nbPieces * 3;
        
        while (compteurPiecesDeplacees < nbPieces || deplacementsEffectues < nbDeplacementsMin) {
            // Trouver la case vide
            int[] posVide = trouverPositionVide();
            int lVide = posVide[0];
            int cVide = posVide[1];
            
            // Récupérer toutes les pièces déplaçables
            List<int[]> deplacementsPossibles = new ArrayList<>();
            List<int[]> piecesNonDeplacees = new ArrayList<>();
            
            // Vérifier les 4 directions
            if (lVide > 0) {
                int[] pos = new int[]{lVide - 1, cVide};
                deplacementsPossibles.add(pos);
                int valeurPiece = grille[pos[0]][pos[1]];
                if (valeurPiece != CASE_VIDE && !piecesDeplacees[valeurPiece]) {
                    piecesNonDeplacees.add(pos);
                }
            }
            if (lVide < lignes - 1) {
                int[] pos = new int[]{lVide + 1, cVide};
                deplacementsPossibles.add(pos);
                int valeurPiece = grille[pos[0]][pos[1]];
                if (valeurPiece != CASE_VIDE && !piecesDeplacees[valeurPiece]) {
                    piecesNonDeplacees.add(pos);
                }
            }
            if (cVide > 0) {
                int[] pos = new int[]{lVide, cVide - 1};
                deplacementsPossibles.add(pos);
                int valeurPiece = grille[pos[0]][pos[1]];
                if (valeurPiece != CASE_VIDE && !piecesDeplacees[valeurPiece]) {
                    piecesNonDeplacees.add(pos);
                }
            }
            if (cVide < colonnes - 1) {
                int[] pos = new int[]{lVide, cVide + 1};
                deplacementsPossibles.add(pos);
                int valeurPiece = grille[pos[0]][pos[1]];
                if (valeurPiece != CASE_VIDE && !piecesDeplacees[valeurPiece]) {
                    piecesNonDeplacees.add(pos);
                }
            }
            
            // Choisir une pièce à déplacer
            int[] choix;
            if (!piecesNonDeplacees.isEmpty() && compteurPiecesDeplacees < nbPieces) {
                // Priorité aux pièces jamais déplacées
                choix = piecesNonDeplacees.get(rand.nextInt(piecesNonDeplacees.size()));
                int valeurPiece = grille[choix[0]][choix[1]];
                if (!piecesDeplacees[valeurPiece]) {
                    piecesDeplacees[valeurPiece] = true;
                    compteurPiecesDeplacees++;
                }
            } else {
                // Sinon, prendre au hasard parmi toutes
                choix = deplacementsPossibles.get(rand.nextInt(deplacementsPossibles.size()));
            }
            
            // Effectuer le déplacement (sans incrémenter nbCoups car c'est le mélange)
            deplacerPourMelange(choix[0], choix[1]);
            deplacementsEffectues++;
        }
        
        // Réinitialiser le compteur de coups car c'est le mélange, pas le jeu
        this.nbCoups = 0;
        fireChangement();
    }
    
    /**
     * Méthode privée pour déplacer pendant le mélange sans incrémenter nbCoups
     */
    private void deplacerPourMelange(int l, int c) { 
        int[] posVide = trouverPositionVide();
        int lVide = posVide[0];
        int cVide = posVide[1];
        
        // Vérifier si la pièce est déplaçable
        if ((Math.abs(l - lVide) + Math.abs(c - cVide)) == 1) {
            // Échanger les valeurs
            grille[lVide][cVide] = grille[l][c];
            grille[l][c] = CASE_VIDE;
        }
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
        fireChangement(); // Notifier les vues
        return true;
    }
    
    /**
     * Vérifie si la pièce à (l, c) est déplaçable
     */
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
    
    /**
     * Trouve la position de la case vide
     * @return un tableau [ligne, colonne] de la case vide
     */
    private int[] trouverPositionVide() {
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (grille[i][j] == CASE_VIDE) {
                    return new int[]{i, j};
                }
            }
        }
        return null; // Normalement jamais
    }
    
    // Getters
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