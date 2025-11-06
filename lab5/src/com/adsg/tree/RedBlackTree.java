package com.adsg.tree;

public class RedBlackTree<T extends Comparable<T>> {
	/**
	 * Reference to the root of the tree
	 */
	public Node root;

	/**
	 * This is the public insert method, i.e. the one that the outside world will
	 * invoke. It then kicks off a recursive method to "walk" through down through
	 * the tree - this is possible because each sub-tree is itself a tree.
	 * 
	 * @param value Object to insert into the tree
	 */
	public void insert(T value) {
		Node node = new Node(value); // Create the Node to add

		// Special case that cannot be handled recursively
		if (root == null) {
			root = node;

			// making the first node be black
			node.nodeColourRed = false;
			return;
		}

		// Initially we start at the root. Each subsequent recursive call will be to a
		// left or right subtree.
		insertRec(root, node);

		// now node is added we have to make it either red or black.
		handleRedBlack(node);

	}

	/**
	 * 
	 * @param subTreeRoot The SubTree to insert into
	 * @param node        The Node that we wish to insert
	 */
	protected void insertRec(Node subTreeRoot, Node node) {

		// Note the call to the compareTo() method. This is only possible if our objects
		// implement
		// the Comparable interface.
		if (node.value.compareTo(subTreeRoot.value) < 0) {

			// This is our terminal case for recursion. We should be going left but there is
			// no leaf node there so that is obviously where we must insert
			if (subTreeRoot.left == null) {
				subTreeRoot.left = node;
				node.parent = subTreeRoot;
				return; // return here is unnecessary
			} else { // Note that this allows duplicates!

				// Now our new "root" is the left subTree
				insertRec(subTreeRoot.left, node);
			}
		}
		// Same logic for the right subtree
		else {
			if (subTreeRoot.right == null) {
				subTreeRoot.right = node;
				node.parent = subTreeRoot;
				return;
			} else {
				insertRec(subTreeRoot.right, node);
			}
		}
	}

	/**
	 * Should traverse the tree "in-order." See the notes
	 */
	public void inOrderTraversal() {
		// start at the root and recurse
		recInOrderTraversal(root);
	}

	public void preOrderTraversal() {
		// start at the root and recurse
		recPreOrderTraversal(root);
	}

	public void postOrderTraversal() {
		// start at the root and recurse
		recPostOrderTraversal(root);
	}

	/**
	 * finds the highest value by checking the right node over and over until null
	 * 
	 * @return highest value in the tree
	 */
	public T findMaximum() {
		if (root == null)
			return null; // empty tree case

		Node current = root;
		while (current.right != null) {
			current = current.right;
		}
		return current.value;
	}

	/**
	 * checks left until smallest value is found
	 * 
	 * @return smallest value in the tree
	 */
	public T findMinimum() {
		return recFindMinimum(root);
	}

	/**
	 * checks left until smallest value is found
	 * 
	 * @return smallest value in the tree
	 */
	private T recFindMinimum(Node subTreeRoot) {
		if (subTreeRoot == null) {
			return null;
		}
		if (subTreeRoot.left == null) {
			return subTreeRoot.value;
		}
		return recFindMinimum(subTreeRoot.left);

	}

	public T find(T searchVal) {
		// start at the root and recurse
		return recFind(root, searchVal);
	}

	private T recFind(Node subTreeRoot, T searchVal) {
		if (subTreeRoot == null)
			return null;

		if (subTreeRoot.value.equals(searchVal)) {
			return subTreeRoot.value;
		} else if (subTreeRoot.value.compareTo(searchVal) > 0) {
			return recFind(subTreeRoot.left, searchVal);
		} else {
			return recFind(subTreeRoot.right, searchVal);
		}

	}

	/**
	 * This allows us to recursively process the tree "in-order". Note that it is
	 * private
	 * 
	 * @param subTreeRoot
	 */
	protected void recInOrderTraversal(Node subTreeRoot) {
		if (subTreeRoot == null)
			return;

		recInOrderTraversal(subTreeRoot.left);
		processNode(subTreeRoot);
		recInOrderTraversal(subTreeRoot.right);
	}

	private void recPreOrderTraversal(Node subTreeRoot) {
		if (subTreeRoot == null)
			return;

		processNode(subTreeRoot);
		recPreOrderTraversal(subTreeRoot.left);
		recPreOrderTraversal(subTreeRoot.right);
	}

	private void recPostOrderTraversal(Node subTreeRoot) {
		if (subTreeRoot == null)
			return;

		recPostOrderTraversal(subTreeRoot.left);
		recPostOrderTraversal(subTreeRoot.right);
		processNode(subTreeRoot);
	}

	/**
	 * Do some "work" on the node - here we just print it out
	 * 
	 * @param currNode
	 */
	private void processNode(Node currNode) {
		System.out.println(currNode.toString());
	}

	/**
	 * 
	 * @return The number of nodes in the tree
	 */
	public int countNodes() {
		return recCountNodes(root);
	}

	/**
	 * Note: This is a practical example of a simple usage of pre-order traversal
	 * 
	 * @param subTreeRoot
	 * @return
	 */
	private int recCountNodes(Node subTreeRoot) {
		if (subTreeRoot == null)
			return 0;

		// Look at the pre-order. "Count this node and THEN count the left and right
		// subtrees recursively
		return 1 + recCountNodes(subTreeRoot.left) + recCountNodes(subTreeRoot.right);
	}

	/**
	 * Rotates the entire tree to the left. This effectively promotes the right
	 * child of the root to become the new root and moves the original root to be
	 * the left child of the new root.
	 */
	public void rotateTreeLeft() {
		root = rotateSubTreeLeft(root);
	}

	/**
	 * Performs a left rotation on the specified subtree.
	 * 
	 * @param subTreeRoot The subtree to rotate
	 * @return The new root of the rotated subtree
	 */
	private Node rotateSubTreeLeft(Node subTreeRoot) {
	    if (subTreeRoot == null || subTreeRoot.right == null) return subTreeRoot;

	    Node newRoot = subTreeRoot.right;
	    Node beta = newRoot.left;

	    // Perform rotation
	    newRoot.left = subTreeRoot;
	    newRoot.parent = subTreeRoot.parent;   // inherit gpParent for caller to attach
	    subTreeRoot.parent = newRoot;

	    // Move beta to subTreeRoot.right
	    subTreeRoot.right = beta;
	    if (beta != null) beta.parent = subTreeRoot;

	    return newRoot;
	}

	/**
	 * Rotates the entire tree to the right. This effectively promotes the left
	 * child of the root to become the new root and moves the original root to be
	 * the right child of the new root.
	 */
	public void rotateTreeRight() {
		root = rotateSubTreeRight(root);
	}

	/**
	 * Performs a right rotation on the specified subtree.
	 * 
	 * @param subTreeRoot The subtree to rotate
	 * @return The new root of the rotated subtree
	 */
	private Node rotateSubTreeRight(Node subTreeRoot) {
	    if (subTreeRoot == null || subTreeRoot.left == null) return subTreeRoot;

	    Node newRoot = subTreeRoot.left;
	    Node beta = newRoot.right;

	    // Perform rotation
	    newRoot.right = subTreeRoot;
	    newRoot.parent = subTreeRoot.parent;   // inherit gpParent for caller to attach
	    subTreeRoot.parent = newRoot;

	    // Move beta to subTreeRoot.left
	    subTreeRoot.left = beta;
	    if (beta != null) beta.parent = subTreeRoot;

	    return newRoot;
	}

	/**
	 * Note: This method may be called recursively but only for the case where the
	 * Uncle is red (assuming that the parent node is red - which is a violation, of
	 * course)
	 * 
	 * @param newNode
	 */
	void handleRedBlack(Node newNode) {
		// terminating case for "back" recursion - e.g. case 3 (video)
		if (newNode == root) {
			newNode.nodeColourRed = false;
			return;
		}
		Node uncle;
		Node parent = newNode.parent;
		Node grandParent = parent.parent;
		// Now that it's inserted we try to ensure that it's a RedBlack Tree
		// Check if parent is red. This is a violation. I (the new node) am red
		// so my parent cannot also be red!
		if (parent.nodeColourRed) {
			// important that we figure out where the uncle is
			// relative to the current node
			if (uncleOnRightTree(newNode)) {
				uncle = getRightUncle(newNode);
			} else {
				uncle = getLeftUncle(newNode);
			}
			// Now we need to check if x's uncle is RED (Grandparent must
			// have been black)
			// This is case 3 according to the video
			// (https://www.youtube.com/watch?v=g9SaX0yeneU)
			if ((uncle != null) && (uncle.nodeColourRed)) {
				// Recolour parent and uncle to black
				parent.nodeColourRed = false;
				uncle.nodeColourRed = false;

				// Recolour grandparent to red (it might violate higher up)
				grandParent.nodeColourRed = true;

				// Recurse upwards to check if grandparent now causes a violation
				handleRedBlack(grandParent);
			}

			// this one handles it if the uncle is black or null
			else if ((uncle == null) || !uncle.nodeColourRed) {
			    Node newSubRoot = null;

			    if (parent == grandParent.left && newNode == parent.left) {
			        newSubRoot = applyLeftLeftCase(grandParent, parent);
			    } else if (parent == grandParent.left && newNode == parent.right) {
			        newSubRoot = applyLeftRightCase(grandParent, parent);
			    } else if (parent == grandParent.right && newNode == parent.right) {
			        newSubRoot = applyRightRightCase(grandParent, parent);
			    } else if (parent == grandParent.right && newNode == parent.left) {
			        newSubRoot = applyRightLeftCase(grandParent, parent);
			    }

			    if (newSubRoot != null) {
			        Node gpParent = newSubRoot.parent;   // we set this in rotate* to inherit old gpParent
			        // reattach newSubRoot to gpParent (or set as root)
			        if (gpParent == null) {
			            root = newSubRoot;
			        } else if (gpParent.left == grandParent) {   // compare to old local
			            gpParent.left = newSubRoot;
			        } else if (gpParent.right == grandParent) {
			            gpParent.right = newSubRoot;
			        }
			        // ensure root.parent == null
			        if (root != null) root.parent = null;
			    }
			}
		}

	}
	
	/**
     * Handles the Left-Left case where both the parent and new node are on the left
     * side of the grandparent. Recolours the parent black and grandparent red,
     * then performs a right rotation around the grandparent.
     *
     * @param grandParent the grandparent node
     * @param parent the parent node
     * @return the new root node of the rotated subtree
     */
	private Node applyLeftLeftCase(Node grandParent, Node parent) {
	    parent.nodeColourRed = false;
	    grandParent.nodeColourRed = true;
	    return rotateSubTreeRight(grandParent);
	}


    /**
     * Handles the Right-Right case where both the parent and new node are on the right
     * side of the grandparent. Recolours the parent black and grandparent red,
     * then performs a left rotation around the grandparent.
     *
     * @param grandParent the grandparent node
     * @param parent the parent node
     * @return the new root node of the rotated subtree
     */
	private Node applyRightRightCase(Node grandParent, Node parent) {
	    parent.nodeColourRed = false;
	    grandParent.nodeColourRed = true;
	    return rotateSubTreeLeft(grandParent);
	}

	/**
     * Handles the Left-Right case where the new node is inserted as the right child
     * of the left child of the grandparent. Performs a left rotation on the parent
     * to convert it into a Left-Left configuration, then applies the Left-Left fix.
     *
     * @param grandParent the grandparent node
     * @param parent the parent node
     * @return the new root node of the rotated subtree
     */
	private Node applyLeftRightCase(Node grandParent, Node parent) {
	    Node newParent = rotateSubTreeLeft(parent);
	    // after this, newParent is where 'parent' was under grandParent.left
	    newParent.parent = grandParent;
	    grandParent.left = newParent;
	    return applyLeftLeftCase(grandParent, newParent); // returns the result of right-rotate(grandParent)
	}

	/**
     * Handles the Right-Left case where the new node is inserted as the left child
     * of the right child of the grandparent. Performs a right rotation on the parent
     * to convert it into a Right-Right configuration, then applies the Right-Right fix.
     *
     * @param grandParent the grandparent node
     * @param parent the parent node
     * @return the new root node of the rotated subtree
     */
	private Node applyRightLeftCase(Node grandParent, Node parent) {
	    Node newParent = rotateSubTreeRight(parent);
	    newParent.parent = grandParent;
	    grandParent.right = newParent;
	    return applyRightRightCase(grandParent, newParent); // returns the result of left-rotate(grandParent)
	}

	/**
	 * Determines whether the uncle of this node is on the right side of the
	 * grandparent.
	 * 
	 * @param node The node whose uncle we’re checking.
	 * @return true if the uncle is on the right side, false if on the left.
	 */
	private boolean uncleOnRightTree(Node node) {
		Node parent = node.parent;
		Node grandParent = parent.parent;
		if (grandParent == null)
			return false; // root case, technically shouldn't happen
		return grandParent.left == parent;
	}

	/**
	 * Gets the right-side uncle of this node (i.e., parent's sibling on the right).
	 * 
	 * @param node The node whose right uncle we want.
	 * @return The right-side uncle node, or null if it doesn’t exist.
	 */
	private Node getRightUncle(Node node) {
		Node grandParent = node.parent.parent;
		if (grandParent == null)
			return null;
		return grandParent.right;
	}

	/**
	 * Gets the left-side uncle of this node (i.e., parent's sibling on the left).
	 * 
	 * @param node The node whose left uncle we want.
	 * @return The left-side uncle node, or null if it doesn’t exist.
	 */
	private Node getLeftUncle(Node node) {
		Node grandParent = node.parent.parent;
		if (grandParent == null)
			return null;
		return grandParent.left;
	}

	/////////////////////////////////////////////////////////////////
	/**
	 * Our Node contains a value and a reference to the left and right subtrees
	 * (initially null)
	 * 
	 * @author dermot.hegarty
	 *
	 */
	protected class Node {
		public T value; // value is the actual object that we are storing
		public boolean nodeColourRed = true; // all nodes start as red
		public Node parent;
		public Node left;
		public Node right;

		public Node(T value) {
			this.value = value;
		}

		@Override
		public String toString() {
			String colour = "Black";
			if (nodeColourRed) // simply changes colour to red if nodeColourRed is true
				colour = "Red";
			return "Node [value=" + value + ", Colour=" + colour + "]";
		}

	}
}
