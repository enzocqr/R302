package myNiceStructures.trees;
import java.util.List;

public class ExerciceB {

    public static <V> void afficherFils(Tree<V> arbre) {
        int n = arbre.getForest().size();
        String description;
        switch (n) {
            case 0:  description = "aucun sous-arbre"; break;
            case 1:  description = "un sous-arbre gauche seulement"; break;
            case 2:  description = "un sous-arbre gauche et un sous-arbre droit"; break;
            default: description = "plus de deux fils (non binaire)";
        }
        System.out.println(arbre.getRoot() + " : " + description);
        for (Tree<V> sousArbre : arbre.getForest()) {
            afficherFils(sousArbre);
        }
    }

    public static void main(String[] args) {
        Tree<String> arbre = new SimpleTreeImpl<>("a", List.of(
                new SimpleTreeImpl<>("b", List.of(
                        new SimpleTreeImpl<>("d"),
                        new SimpleTreeImpl<>("e"))),
                new SimpleTreeImpl<>("c", List.of(
                        new SimpleTreeImpl<>("f"),
                        new SimpleTreeImpl<>("g")))));
        afficherFils(arbre);
    }
}

