import model.PuzzleModel;
import view.ViewGraphique;

public class TestViewGraphique {

    public static void main(String[] args) {

        PuzzleModel modele = new PuzzleModel(4,4);

        new ViewGraphique(modele);

        modele.melanger();
    }
}
