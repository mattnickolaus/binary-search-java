package edu.psu.ist;

import java.util.ArrayList;
import java.util.Objects;

public class BinarySearchTree<T extends Comparable<T>> {
    protected Node<T> root;

    public BinarySearchTree() {
        this.root = null;
    }



    /**
     * Inserts into the BST (kickoff method)
     * @param value the data to insert
     * Additionally throws IllegalArgumentException if the node already exists
     * Then inserts node
     */
    public void insert (T value) {
        if (contains(value)){
            throw new IllegalArgumentException("Node Value already exists");
        }
        this.root = this.insert(this.root, value);
    }

    /**
     * Inserts into BST
     * @param current the current node that the recursion is operating on
     * @param value the data to insert
     * @return the inserted node
     */
    private Node<T> insert(Node<T> current, T value) {

        // if the current is null, just set the root to the new node
        if (current == null) {
            return new Node(value);
        }
        // compare the data to the current node to see which way to traverse
        if (value.compareTo(current.value) < 0) { //value < current.value
            current.left = this.insert(current.left, value);
        } else if (value.compareTo(current.value) > 0) { // value > current.value
            current.right = this.insert(current.right, value);
        }
        // if the value is already there, just return the existing node
        return current;

    }

    /**
     * Deletes node based off value from BST (kickoff method)
     * @param value is the value from the node we want to delete
     * Additionally throws IllegalArgumentException if the node does not exist
     * if not it deletes the node
     */
    public void delete(T value) {
        // kick off method
        if(!contains(value)){
            throw new IllegalArgumentException("Node Value does not exist in tree");
        }
        this.root = delete(this.root, value);
    }

    /**
     * Deletes node (recursive method)
     * @param current current is the node the method is currently valuating (always starts at root)
     * @param value is the value from the node we want to delete
     * @return the deleted node or the reset node value
     */

    // recursive
    private Node<T> delete(Node<T> current, T value) {
        // find the location of the node that contains that value
        if (current == null) {
            return null;
        }
        if (value == current.value){
            // Node to be deleted found!

            // If the node is a leaf node then we just delete it
            if (current.left == null && current.right == null) {
                return null;
            }
            // If the Node has one child we return the non-null child
            if (current.right == null) {
                return current.left;
            }
            if (current.left == null) {
                return current.right;
            }

            // If the node has two children
            // We first find the smallest node of the current(to be deleted)'s right subtree
            T smallestValue = findSmallestNode(current.right);
            // We set that to the current value
            current.value = smallestValue;
            // And then we delete it from the right subtree
            current.right = delete(current.right, smallestValue);
            return current;


        }
        // searches for if the value is less than current value and recursively runs delete to the left
        if (value.compareTo(current.value) < 0) { //value < current.value
            current.left = delete(current.left, value);
            return current;
        }
        // otherwise searches (if greater) than current value and recursively runs delete to the right
        current.right = delete(current.right, value);

        return current;
    }


    /**
     *  findSmallestNode is a method that returns the value of the smallest node
     * @param current is the current node being evaluated
     * @return value of the smallest node
     */
    private T findSmallestNode(Node<T> current) {
        while (current.left != null) {
            current = current.left;
        }
        return current.value;
    }


    /**
     * Separates the BST into an ArrayList of Nodes that are greater than or equal in value (kickoff)
     * @param value of type T that we want to find all nodes >=
     * @return an ArrayList of Nodes of type T
     */
    public ArrayList<Node<T>> partition(T value) {
        ArrayList<Node<T>> partitionList = new ArrayList<>();
        return this.partition(this.root, value, partitionList);
    }


    /**
     * Partitions Nodes (recursive)
     * @param current node being evaluated (starts at root)
     * @param value of type T that has the value we want to compare to >=
     * @param partition an ArrayList of Nodes that we want to store all nodes that meet conditions
     * @return an ArrayList of Nodes of Type T
     */
    private ArrayList<Node<T>> partition(Node<T> current, T value, ArrayList<Node<T>> partition) {
        if (current != null) {
            if (current.value.compareTo(value) >= 0){ //current.value >= value
                partition.add(current);
            }
            partition(current.right, value, partition);
            partition(current.left, value, partition);

        }
        return partition;
    }


    /**
     * For testing purposes - Deconstructs ArrayList of Nodes into an ArrayList of values of type T
     * @param partition an ArrayList of Nodes of Type T
     * @return an ArrayList of value of type T
     */
    //Testing Arraylist
    public ArrayList<T> getValuesFromPartition (ArrayList<Node<T>> partition) {
        ArrayList<T> intValues = new ArrayList<>();
        for (Node<T> nodes : partition) {
            intValues.add(nodes.value);
        }
        return intValues;
    }


    /**
     * Contains is a method tests if a node exists in the BST (based on it value)(kickoff)
     * @param value of type T which we will be trying to find in the BST
     * @return a boolean value of true or false if the value exists in BST
     */
    public boolean contains(T value) {
        return contains(this.root, value);
    }

    /**
     * Contains (recursive)
     * @param current node that is currently being evaluated (starts at root)
     * @param value of type T which we will be trying to find in the BST
     * @return a boolean value of true or false if the value exists in BST
     */
    private boolean contains(Node<T> current, T value) {
        // return false if you hit a null
        if (current == null){
            return false;
        }
        // return true if the value is equal
        if (Objects.equals(value, current.value)){
            return true;
        }
        // if the value is less than the current value it recursively calls contains on the left subtree
        if (value.compareTo(current.value) < 0) { // value < current.value
            return contains(current.left, value);
        } else { // otherwise it calls contains recursively on the right subtree
            return contains(current.right, value);
        }
    }


    /**
     * Travels through the BST in Preorder Traversal steps and prints the values of the tree (kickoff)
     * @return a String that contains the values.toString from nodes in the BST
     */
    public String preorderTraversal() {
        return this.preorderTraversal(this.root);
    }

    /**
     * preorderTraversal (recursive)
     * @param current the node of type T that we extract the value from and put into a stringBuilder
     * @return the String that contains values from our BST
     */
    private String  preorderTraversal(Node<T> current) {
        StringBuilder stringBuilder = new StringBuilder();

        // check if there is anything to add to the string (if current is null)
        if (current != null){
            // appends the current node
            stringBuilder.append(current.value);
            stringBuilder.append(" ");
            // now prints the left node
            stringBuilder.append(this.preorderTraversal(current.left));
            // then prints the right node
            stringBuilder.append(this.preorderTraversal(current.right));
        }
        return stringBuilder.toString();
    }

}
