package myNiceStructures.trees;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorTreeWidth<V> implements Iterator<V> {

    private final Iterator<V> delegate;

    public IteratorTreeWidth(Tree<V> arbre) {
        List<V> valeurs = new ArrayList<>();
        arbre.processNodesWidth(valeurs::add);        // parcours en largeur
        this.delegate = valeurs.iterator();
    }

    @Override
    public boolean hasNext() {
        return this.delegate.hasNext();
    }

    @Override
    public V next() {
        return this.delegate.next();
    }
}
