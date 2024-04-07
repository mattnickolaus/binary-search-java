package edu.psu.ist;

import java.util.ArrayList;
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


    public void delete(Integer value) {
        // kick off method
        if(!contains(value)){
            throw new IllegalArgumentException("Node Value does not exist in tree");
        }
        this.root = delete(this.root, value);
    }

    // recursive
    private Node delete(Node current, Integer value) {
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
            Integer smallestValue = findSmallestNode(current.right);
            // We set that to the current value
            current.value = smallestValue;
            // And then we delete it from the right subtree
            current.right = delete(current.right, smallestValue);
            return current;


        }
        // searches for if the value is less than current value and recursively runs delete to the left
        if (value < current.value) {
            current.left = delete(current.left, value);
            return current;
        }
        // otherwise searches (if greater) than current value and recursively runs delete to the right
        current.right = delete(current.right, value);

        return current;
    }

    private Integer findSmallestNode(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.value;
    }


    public ArrayList<Node> partition(Integer value) {
        ArrayList<Node> partitionList = new ArrayList<>();
        return this.partition(this.root, value, partitionList);
    }

    private ArrayList<Node> partition(Node current, Integer value, ArrayList<Node> partition) {
        if (current != null) {
            if (current.value >= value){
                partition.add(current);
            }
            partition(current.right, value, partition);
            partition(current.left, value, partition);

        }
        return partition;
    }

    //Testing Arraylist
    public ArrayList<Integer> getValuesFromPartition (ArrayList<Node> partition) {
        ArrayList<Integer> intValues = new ArrayList<>();
        for (Node nodes : partition) {
            intValues.add(nodes.value);
        }
        return intValues;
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
