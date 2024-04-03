package edu.psu.ist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BinarySearchTreeTests {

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

        tree.insert(50); // !!Not finished this just adds without error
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
}
