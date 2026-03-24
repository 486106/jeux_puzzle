import model.PuzzleModel;
import view.ViewConsole;
import controllers.ControllerPuzzle;
public class Main {
    public static void main(String[] args) {
        // Créer le modèle (4x4 par défaut)
        PuzzleModel modele = new PuzzleModel(4, 4);
        
        // Créer le contrôleur (branché sur le modèle)
        ControllerPuzzle controller = new ControllerPuzzle(modele);
        
        // Créer la vue console et lancer le jeu
        ViewConsole vue = new ViewConsole(modele);
        vue.jouer();
        
    }
}
