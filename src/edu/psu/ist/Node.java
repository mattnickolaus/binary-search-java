/*
 * Filename: Node.java
 * Short description: This class...
 * IST 311 Assignment:
 * @author  Matthew Nickolaus
 * @version 4/3/2024
 */

/**
 * @author mattn
 * @version 1.0 4/3/2024
 */

package edu.psu.ist;

public class Node {
    // Instance Variables -- define your private data
    Integer value;
    Node left;
    Node right;


    // Constructors
    public Node(Integer value) {
        // initialize default values
        this.value = value;
        this.left = null;
        this.right = null;
    }

}
