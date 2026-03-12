package view;

import java.util.Scanner;
import model.PuzzleModel;
import utils.EcouteurModele;

public class ViewConsole implements EcouteurModele {
    private PuzzleModel modele;
    private Scanner scanner;
    
    public ViewConsole(PuzzleModel modele) {
        this.modele = modele;
        this.scanner = new Scanner(System.in);
        
        // S'enregistrer comme écouteur
        this.modele.ajoutEcouteur(this);
    }
    
    @Override
    public void modeleMisAJour(Object source) {
        // Quand le modèle change, on réaffiche la grille
        afficherGrille();
        
        if (modele.estResolu()) {
            System.out.println("BRAVO ! Vous avez résolu le puzzle en " + modele.getNbCoups() + " coups !");
            System.out.println("Temps de jeux : " + modele.getTempsEcoule() + " secondes");
        }
    }
    
    public void afficherGrille() {
        System.out.println("\n┌───┬───┬───┬───┐");
        for (int i = 0; i < modele.getLignes(); i++) {
            System.out.print("│");
            for (int j = 0; j < modele.getColonnes(); j++) {
                int val = modele.getValeur(i, j);
                if (val == 0) {
                    System.out.print("   │"); // Case vide
                } else {
                    System.out.printf(" %2d│", val);
                }
            }
            System.out.println();
            if (i < modele.getLignes() - 1) {
                System.out.println("├───┼───┼───┼───┤");
            }
        }
        System.out.println("└───┴───┴───┴───┘");
        System.out.println("Coups: " + modele.getNbCoups());
    }
    
    public void jouer() {
        System.out.println("=== JEU DE TAQUIN ===");
        System.out.println("Commandes:");
        System.out.println("  - Entrer 'l c' pour déplacer la pièce à la ligne l, colonne c");
        System.out.println("  - Entrer 'm' pour mélanger");
        System.out.println("  - Entrer 'q' pour quitter");
        System.out.println("Les lignes et colonnes sont de 0 à " + (modele.getLignes() - 1));
        
        modele.melanger(); // Mélanger au début
       // afficherGrille();
        
        boolean continuer = true;
        while (continuer && !modele.estResolu()) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();
            
            if (input.equals("q")) {
                continuer = false;
                System.out.println("Au revoir !");
            } 
            else if (input.equals("m")) {
                modele.melanger();
            } 
            else {
                try {
                    String[] parts = input.split(" ");
                    if (parts.length == 2) {
                        int l = Integer.parseInt(parts[0]);
                        int c = Integer.parseInt(parts[1]);
                        
                        if (modele.estDeplacable(l, c)) {
                            modele.deplacer(l, c);
                        } else {
                            System.out.println("Cette pièce n'est pas déplaçable !");
                        }
                    } else {
                        System.out.println("Format incorrect. Utilisez 'l c' (ex: 2 3)");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Veuillez entrer des nombres valides");
                }
            }
        }
        
        scanner.close();
    }
}
