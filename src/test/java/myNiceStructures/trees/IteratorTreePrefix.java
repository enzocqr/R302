package myNiceStructures.trees;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorTreePrefix<V> implements Iterator<V> {

    private final Iterator<V> delegate;

    public IteratorTreePrefix(Tree<V> arbre) {
        List<V> valeurs = new ArrayList<>();          // 1) liste vide
        arbre.processNodesPrefix(valeurs::add);       // 2) remplie par le parcours préfixe
        this.delegate = valeurs.iterator();           // 3) on range son itérateur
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