package myNiceStructures.trees;

public abstract class AbstractTreeImpl<V> implements Tree<V> {
    @Override
    public boolean isLeaf () {
// TODO
        return this.getForest().isEmpty();
    }
    @Override
    public int getNumNodes () {
// TODO : meme code que dans MiniTree
        int total = 1;
        for ( Tree<V> sousArbre : this.getForest() ) { // un tour par fils direct de this
            // ( indice : quelle methode donne le nombre de noeuds d ’ un sous - arbre ?)
            total += sousArbre.getNumNodes();
        }
        return total ;
    }

    @Override
    public int getNumLeaves () {
        throw new UnsupportedOperationException (" a ecrire ") ;
    }

    public boolean isBinary() {
        return estBinaire(this);
    }

    private static <V> boolean estBinaire(Tree<V> arbre) {
        if (arbre.getForest().size() > 2) {              // ce nœud a trop de fils ? alors faux
            return false;
        }
        for (Tree<V> sousArbre : arbre.getForest()) {
            if (!estBinaire(sousArbre)) {                // un sous-arbre non binaire ? alors faux
                return false;
            }
        }
        return true;
    }

    public double getAverageHeight() {
        int[] acc = new int[2];                     // acc[0] = somme des profondeurs, acc[1] = nombre de feuilles
        accumuler(this, 0, acc);
        return (double) acc[0] / acc[1];            // division en double, pas en int
    }

    private static <V> void accumuler(Tree<V> arbre, int profondeur, int[] acc) {
        if (arbre.getForest().isEmpty()) {          // feuille : on l'enregistre
            acc[0] += profondeur;
            acc[1]++;
            return;
        }
        for (Tree<V> sousArbre : arbre.getForest()) {
            accumuler(sousArbre, profondeur + 1, acc);   // les fils sont un niveau plus bas
        }
    }
}