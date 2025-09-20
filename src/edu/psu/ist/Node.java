/*
 * Filename: Node.java
 * Short description: This class creates the Node class used for building our BST
 * IST 311 Assignment: pa03
 * @author  Matthew Nickolaus
 * @version 4/3/2024
 */

/**
 * @author mattn
 * @version 1.0 4/3/2024
 */

package edu.psu.ist;

public class Node<T extends Comparable<T>> {
    // Instance Variables -- define your private data
    T value;
    Node<T> left;
    Node<T> right;


    // Constructors
    public Node(T value) {
        // initialize default values
        this.value = value;
        this.left = null;
        this.right = null;
    }

}
