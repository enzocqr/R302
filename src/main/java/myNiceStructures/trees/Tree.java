/*
 * Copyright (C) 2022 IUT Laval - Le Mans Université.
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301  USA
 */
package myNiceStructures.trees;

import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/**
 *
 * @author Rémi Venant
 * @param <V> type de valeurs stockées dans l'arbre.
 */
public interface Tree<V> extends Iterable<V> {

    /**
     * Fournit la valeur de la racine de l'arbre.
     *
     * @return la racine
     */
    V getRoot();

    /**
     * Définit la valeur de la racine de l'arbe.
     *
     * @param valeur la valeur
     */
    void setRoot(V valeur);

    /**
     * Fournit les sous-arbres.
     *
     * @return la forêt
     */
    List<Tree<V>> getForest();

    /**
     * Indique si l'arbre est une feuille.
     *
     * @return vrai si la foret du noeud est vide, faux sinon
     */
    boolean isLeaf();

    /**
     * Fournit le nombre de noeuds de l'arbre.
     *
     * @return le nombre de noeuds
     */
    int getNumNodes();

    /**
     * Fournit le nombre de feuilles de l'arbre.
     *
     * @return le nombre de feuilles
     */
    int getNumLeaves();

    /**
     * Calcul la hauteur de l'arbre. La hauteur est la longueur du chemin de
     * plus long entre la racine et les feuilles de l'arbre.
     *
     * @return la hauteur de l'arbre
     */
    int getHeight();

    /**
     * Indique si l'arbre contient la valeur (possiblement null).
     *
     * @param value la valeur à rechercher
     * @return vrai si au moins une valeur d'un noeud est égale à value, faux
     * sinon
     */
    boolean contains(V value);

    /**
     * Parcours l'arbre en profondeur préfixe et applique le traitement fourni
     * sur chaque valeur de noeuds.
     *
     * @param nodeProcessor le traitement à appliquer à chaque noeud
     */
    void processNodesPrefix(Consumer<V> nodeProcessor);

    /**
     * Parcours l'arbre en profondeur suffixe et applique le traitement fourni
     * sur chaque valeur de noeuds.
     *
     * @param nodeProcessor le traitement à appliquer à chaque noeud
     */
    void processNodesSuffix(Consumer<V> nodeProcessor);

    /**
     * Parcours l'arbre en largeur et applique le traitement fourni sur chaque
     * valeur de noeuds.
     *
     * @param nodeProcessor le traitement à appliquer à chaque noeud
     */
    void processNodesWidth(Consumer<V> nodeProcessor);

    /**
     * Génère un intérateur des valeurs des noeuds via un parcour préfixe.
     *
     * @return l'iterateur
     */
    Iterator<V> iteratorPrefix();

    /**
     * Génère un intérateur des valeurs des noeuds via un parcour suffixe.
     *
     * @return l'iterateur
     */
    Iterator<V> iteratorSuffix();

    /**
     * Génère un intérateur des valeurs des noeuds via un parcour en largeur.
     *
     * @return l'iterateur
     */
    Iterator<V> iteratorWidth();
}
