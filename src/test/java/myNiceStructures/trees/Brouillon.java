package myNiceStructures.trees ;
public class Brouillon {
    /** Fourni : renvoie les valeurs de l ’ arbre en parcours prefixe . */
    static String prefixe(Tree<Integer>arbre) {
        StringBuilder sb = new StringBuilder () ;
        for ( Integer v : arbre ) {
            sb.append(v).append(" ");
        }
        return sb . toString () . trim () ;
    }
    public static void main ( String [] args ) throws Exception {
        BinarySearchTree < Integer > t = TestingTreeGenerator .
                generateArbreTestABR () ;
        System . out . println ( prefixe ( t ) ) ;
// TODO : vos essais , au fil des etapes
    }
}