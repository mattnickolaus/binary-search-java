package edu.psu.ist;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchTreeTests<T extends Comparable<T>> {

    @Test
    public void testInsert() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);

        assertEquals(100, tree.root.value);
        assertEquals(50, tree.root.left.value);
        assertEquals(150, tree.root.right.value);
        assertEquals(101, tree.root.right.left.value);
    }

    @Test
    public void testInsertOfExistingValue (){
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);

        boolean testBool = true;

        try {
            tree.insert(50);
        } catch (IllegalArgumentException e){
            testBool = false;
        }

        assertFalse(testBool);
         // Throws IllegalArgumentException: Node Value already exists
    }

    @Test
    public void testDeleteWithNoChildren() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);

        // Proving the state of the tree
        assertEquals("100 50 150 101 141 ", tree.preorderTraversal());

        // Node with no children
        tree.delete(50);
        assertNull(tree.root.left);
        assertEquals("100 150 101 141 ", tree.preorderTraversal());
        assertFalse(tree.contains(50));
    }

    @Test
    public void testDeleteWithOneChild() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);

        // Proving the state of the tree
        assertEquals("100 50 150 101 141 ", tree.preorderTraversal());

        // Node with One child
        tree.delete(101);
        assertFalse(tree.contains(101));
        assertEquals("100 50 150 141 ", tree.preorderTraversal());
        assertEquals(141, tree.root.right.left.value);
    }

    @Test
    public void testDeleteWithTwoChildren() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(102);
        tree.insert(101);
        tree.insert(141);

        // Proving the state of the tree
        assertEquals("100 50 150 102 101 141 ", tree.preorderTraversal());

        // Node with 2 children
        tree.delete(102);
        assertFalse(tree.contains(102));
        assertEquals("100 50 150 141 101 ", tree.preorderTraversal());
        assertEquals(141, tree.root.right.left.value);
    }

    @Test
    public void testDeleteRoot() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);

        // Proving the state of the tree
        assertEquals("100 50 150 101 141 ", tree.preorderTraversal());

        // Delete root node
        tree.delete(100);
        assertFalse(tree.contains(100));
        assertEquals("101 50 150 141 ", tree.preorderTraversal());
        assertEquals(101, tree.root.value);
    }

    @Test
    public void testDeleteNonExistingValue (){
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);

        boolean testBool = true;

        try {
            tree.delete(49);
        } catch (IllegalArgumentException e){
            testBool = false;
        }

        assertFalse(testBool);
        // Throws the IllegalArgumentException: Node Value already exists
    }


    @Test
    public void testPreorderTraversal() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);

        assertEquals("100 50 150 101 141 ", tree.preorderTraversal());
    }


    @Test
    public void testContains() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);

        assertTrue(tree.contains(100));
        assertTrue(tree.contains(141));
        assertTrue(tree.contains(101));

        assertFalse(tree.contains(59));

    }

    @Test
    public void testPartition(){
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(100);
        tree.insert(50);
        tree.insert(150);
        tree.insert(101);
        tree.insert(141);


        assertEquals("100 50 150 101 141 ", tree.preorderTraversal());


        ArrayList<T> test = tree.partition(101);
        ArrayList<T> valuesOfPartition = tree.getValuesFromPartition(test);


        ArrayList<Integer> output = new ArrayList<>();
        output.add(150);
        output.add(101);
        output.add(141);

        // For the test purposes the ordering of the ArrayList matters. However,
        // partition is correctly grabbing all nodes that are greater than.

        assertEquals(output.toString(), valuesOfPartition.toString());
    }


}
