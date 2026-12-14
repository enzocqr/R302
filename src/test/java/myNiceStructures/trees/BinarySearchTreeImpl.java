package myNiceStructures.trees;

import myNiceStructures.trees.exceptions.ImpossibleDeletion;
import myNiceStructures.trees.exceptions.ImpossibleInsertion;
import myNiceStructures.trees.exceptions.ValueNotFound;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class BinarySearchTreeImpl <K extends Comparable<K>>
        extends AbstractTreeImpl<K> implements BinarySearchTree<K>{

    // TODO : trois champs prives :
    private K root;// root ( type K ) la valeur
    private BinarySearchTree<K> sag;// sag ( type BinarySearchTreeImpl <K >) le sous - arbre gauche
    private BinarySearchTree<K> sad;// sad ( type BinarySearchTreeImpl <K >) le sous - arbre droit
    // ( pourquoi ce type pour sag et sad ? voir l ’ encadre ci - dessous )
    public BinarySearchTreeImpl ( K root ) {
        // TODO : refuser une racine nulle ( lever NullPointerException )
        if(root==null){throw new NullPointerException("la racine est null");}
    // TODO : memoriser la racine ; une feuille n ’ a ni sag ni sad
        this.root = root;
    }
    public BinarySearchTreeImpl ( K root , BinarySearchTree <K > sag ,
                                      BinarySearchTree <K > sad ) {
    // TODO : reutiliser le constructeur precedent avec this ( root )
        this(root);
    // TODO : memoriser sag et sad ( un cast est necessaire : question 1.3)
        this.sag = (BinarySearchTreeImpl)sag;
        this.sad = (BinarySearchTreeImpl)sad;
    }



    @Override
    public BinarySearchTree<K> getLeftSubTree() {
        return sag;
    }

    @Override
    public BinarySearchTree<K> getRightSubTree() {
        return sad;
    }

    @Override
    public BinarySearchTree<K> findSubTree(K key) {
        int cmp = key.compareTo(this.root) ;
        if ( cmp == 0) {
            // TODO : trouve : renvoyer l ’ arbre courant
            return this;
        } else if ( cmp < 0) {
            // TODO : continuer a gauche ... mais le sag peut etre null !
            if(sag != null){return sag.findSubTree(key);}
            return null;
        } else {
            // TODO : continuer a droite ... mais le sad peut etre null !
            if(sad != null){return sad.findSubTree(key);}
            return null;
        }
    }

    @Override
    public K getMin () {
        BinarySearchTreeImpl <K > courant = this ;
        // TODO : tant que courant possede un sag , descendre dans le sag
        while(courant.getLeftSubTree()!=null){
            courant = (BinarySearchTreeImpl)courant.getLeftSubTree();
        }
        // TODO : renvoyer la valeur du noeud courant
        return courant.getRoot();
    }

    @Override
    public K getMax() {
        BinarySearchTreeImpl <K > courant = this ;
        // TODO : tant que courant possede un sad , descendre dans le sad
        while(courant.getRightSubTree()!=null){
            courant = (BinarySearchTreeImpl)courant.getRightSubTree();
        }
        // TODO : renvoyer la valeur du noeud courant
        return courant.getRoot();
    }

    @Override
    public BinarySearchTree<K> add(K key) throws ImpossibleInsertion {
        // refuser une clé nulle
        if (key == null) {
            throw new ImpossibleInsertion("la clé est null");
        }
        // insertion récursive
        addRec(key);
        // renvoyer l'arbre courant pour permettre a.add(1).add(2)
        return this;
    }

    private void addRec(K key) throws ImpossibleInsertion {
        int cmp = key.compareTo(this.root);
        if (cmp == 0) {
            // déjà présent : rien à faire
        } else if (cmp < 0) {
            if (sag == null) {
                // pas de sous-arbre gauche : on crée la feuille ici
                sag = new BinarySearchTreeImpl<>(key);
            } else {
                // sinon on continue l'insertion à gauche
                sag.add(key);
            }
        } else {
            if (sad == null) {
                sad = new BinarySearchTreeImpl<>(key);
            } else {
                sad.add(key);
            }
        }
    }

    @Override
    public BinarySearchTree<K> remove(K key) throws ValueNotFound, ImpossibleDeletion {
        return null;
    }

    @Override
    public K getRoot() {
        return this.root;
    }

    @Override
    public void setRoot(K valeur) {
        // TODO : lever UnsupportedOperationException , avec un message explicite
        throw new UnsupportedOperationException("On ne peut pas modifier la racine d'un ABR");
    }

    @Override
    public List<Tree<K>> getForest() {
        List <Tree<K>> foret = new ArrayList< >(2) ;
        // TODO : ajouter le sag , s ’ il existe
        foret.add(this.sag);
        // TODO : ajouter le sad , s ’ il existe
        foret.add(this.sad);
        // TODO : renvoyer la liste NON MODIFIABLE ( Collections .unmodifiableList )
        return Collections.unmodifiableList(foret);
    }

    @Override
    public boolean isLeaf() {
        return false;
    }

    @Override
    public int getNumNodes() {
        return 0;
    }

    @Override
    public int getNumLeaves() {
        return 0;
    }

    @Override
    public int getHeight() {
        return 0;
    }

    @Override
    public boolean contains(K value) {
        // TODO : une ligne, qui s’appuie sur findSubTree
        return this.findSubTree(value) != null;
    }

    @Override
    public void processNodesPrefix(Consumer<K> nodeProcessor) {

    }

    @Override
    public void processNodesSuffix(Consumer<K> nodeProcessor) {

    }

    @Override
    public void processNodesWidth(Consumer<K> nodeProcessor) {

    }

    @Override
    public Iterator<K> iteratorPrefix() {
        return null;
    }

    @Override
    public Iterator<K> iteratorSuffix() {
        return null;
    }

    @Override
    public Iterator<K> iteratorWidth() {
        return null;
    }

    @Override
    public Iterator<K> iterator() {
        return null;
    }
}
