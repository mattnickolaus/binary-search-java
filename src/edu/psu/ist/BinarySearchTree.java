package edu.psu.ist;

import java.util.Objects;

public class BinarySearchTree<T extends Comparable<T>> {
    protected Node root;

    public BinarySearchTree() {
        this.root = null;
    }



    /**
     * Inserts into the BST (kickoff method)
     * @param value the data to insert
     * @return the inserted node
     */
    public void insert (Integer value) {
        this.root = this.insert(this.root, value);
    }

    /**
     * Inserts into BST
     * @param current the current node that the recursion is operating on
     * @param value the data to insert
     * @return the inserted node
     */
    private Node insert(Node current, Integer value) {

        // if the current is null, just set the root to the new node
        if (current == null) {
            return new Node(value);
        }
        // compare the data to the current node to see which way to traverse
        if (value < current.value) {
            current.left = this.insert(current.left, value);
        } else if (value > current.value) {
            current.right = this.insert(current.right, value);
        }
        // if the value is already there, just return the existing node
        return current;

    }


    public Node delete(Integer value) {
        // kick off method

        // within the recursive method
        // find the location of the node that contains that value
        // is it the root? then reset the root
        // is it a leaf node? then just delete
        // does it only have one child? then reassign the parent pointer to the child
        // doe it have two children? then go left and then all the way right,
        // (smallest value in the largest subtree)
        // then replace the deleted node with that node you just found
        return null;
    }

    // recursive
    private Node delete() {
        return null;
    }




    // kickoff for contains
    public boolean contains(Integer value) {
        return contains(this.root, value);
    }

    private boolean contains(Node current, Integer value) {
        // return false if you hit a null
        if (current == null){
            return false;
        }
        // return true if the value is equal
        if (Objects.equals(value, current.value)){
            return true;
        }
        // if the value is less than the current value it recursively calls contains on the left subtree
        if (value < current.value) {
            return contains(current.left, value);
        } else { // otherwise it calls contains recursively on the right subtree
            return contains(current.right, value);
        }
    }



    public String preorderTraversal() {
        return this.preorderTraversal(this.root);
    }
    private String  preorderTraversal(Node current) {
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
