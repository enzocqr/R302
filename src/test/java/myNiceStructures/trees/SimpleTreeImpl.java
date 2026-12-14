package myNiceStructures.trees;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public class SimpleTreeImpl <V > extends AbstractTreeImpl <V > {
    private V root;
    private List<Tree<V>> forest;
    public SimpleTreeImpl ( V root ) {
        this.root = root;
        this.forest = new ArrayList<>();
    }
    public SimpleTreeImpl ( V root , List < Tree <V > > forest ) {
        this.root = root;
        this.forest = forest;
    }
    @Override
    public V getRoot () {
        return this.root;
    }
    @Override
    public void setRoot ( V root ) {
        this.root = root;
    }
    @Override
    public List < Tree <V > > getForest () {
        return this.forest;
    }

    @Override
    public int getNumLeaves() {
        if (this.getForest().isEmpty()) {          // cas de base : pas de fils = feuille
            return 1;
        }
        int total = 0;
        for (Tree<V> sousArbre : this.getForest()) {
            total += sousArbre.getNumLeaves();     // somme des feuilles de chaque fils
        }
        return total;
    }

    @Override
    public int getHeight() {
        if (this.getForest().isEmpty()) {          // cas de base : feuille
            return 0;
        }
        int hauteurMax = 0;
        for (Tree<V> sousArbre : this.getForest()) {
            hauteurMax = Math.max(hauteurMax, sousArbre.getHeight());
        }
        return 1 + hauteurMax;                     // la racine ajoute un niveau
    }

    @Override
    public boolean contains(V value) {
        if (Objects.equals(this.getRoot(), value)) {   // la racine vaut-elle value ?
            return true;
        }
        for (Tree<V> sousArbre : this.getForest()) {   // sinon, un des fils la contient-il ?
            if (sousArbre.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void processNodesPrefix(Consumer<V> nodeProcessor) {
        nodeProcessor.accept(this.getRoot());                 // racine d'abord
        for (Tree<V> sousArbre : this.getForest()) {
            sousArbre.processNodesPrefix(nodeProcessor);      // puis chaque sous-arbre
        }
    }

    @Override
    public void processNodesSuffix(Consumer<V> nodeProcessor) {
        for (Tree<V> sousArbre : this.getForest()) {
            sousArbre.processNodesSuffix(nodeProcessor);      // d'abord chaque sous-arbre
        }
        nodeProcessor.accept(this.getRoot());                 // racine en dernier
    }

    @Override
    public void processNodesWidth(Consumer<V> nodeProcessor) {
        Queue<Tree<V>> file = new LinkedList<>();
        file.add(this);                                   // l'arbre courant dans la file
        while (!file.isEmpty()) {
            Tree<V> courant = file.remove();              // retire le premier
            nodeProcessor.accept(courant.getRoot());      // traite sa racine
            file.addAll(courant.getForest());             // sous-arbres à la fin de la file
        }
    }

    @Override
    public Iterator<V> iteratorPrefix() {
        return new IteratorTreePrefix<>(this);
    }

    @Override
    public Iterator<V> iteratorSuffix() {
        return new IteratorTreeSuffix<>(this);
    }

    @Override
    public Iterator<V> iteratorWidth() {
        return new IteratorTreeWidth<>(this);
    }

    @Override
    public Iterator<V> iterator() {
        return this.iteratorPrefix();
    }


}
