package com.adsg.tree.tester;

import com.adsg.tree.RedBlackTree;

public class RedBlackTreeTester {
	public static void main(String[] args) {

        RedBlackTree<Integer> tree = new RedBlackTree<>();

        System.out.println("=== TEST 1: Basic Sequence ===");
        int[] test1 = {9, 8, 19, 17, 7, 15, 20, 40};
        runTest(tree, test1);

        System.out.println("\n=== TEST 2: Ascending Order ===");
        int[] test2 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        runTest(new RedBlackTree<>(), test2);

        System.out.println("\n=== TEST 3: Descending Order ===");
        int[] test3 = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        runTest(new RedBlackTree<>(), test3);

        System.out.println("\n=== TEST 4: Mixed Random ===");
        int[] test4 = {10, 85, 15, 70, 20, 60, 30, 50, 65, 80, 90, 40, 5, 55};
        runTest(new RedBlackTree<>(), test4);
    }

    /**
     * Utility method to insert all values from an array into the tree
     * and print the tree after each insertion.
     */
    private static void runTest(RedBlackTree<Integer> tree, int[] values) {
        for (int v : values) {
            System.out.println("\n-- Inserting " + v + " --");
            tree.insert(v);
            System.out.println("Pre-order traversal after insert:");
            tree.preOrderTraversal();
            System.out.println("-----------------------------");
        }

        // Final summary
        System.out.println("\nFinal In-Order Traversal (sorted):");
        tree.inOrderTraversal();
        System.out.println("Max: " + tree.findMaximum());
        System.out.println("Min: " + tree.findMinimum());
        System.out.println("Node Count: " + tree.countNodes());
        System.out.println("==================================\n");
    }
}
