package algodat.tree;

import algodat.queue.LinkedQueue;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Binary Search Tree (BST) storing unique integers.
 * Supports insertion, search, min/max lookup, deletion (leaf, 1-child, 2-children via
 * in-order successor), height, and all four traversals.
 */
public class BinarySearchTree {
    private TreeNode root;
    private int size;

    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }

    public TreeNode getRoot() {
        return root;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Inserts {@code value} into the BST if not already present.
     *
     * @param value the integer to insert
     * @return {@code true} if inserted, {@code false} if duplicate
     */
    public boolean insert(int value) {
        if (root == null) {
            root = new TreeNode(value);
            size = 1;
            return true;
        }
        TreeNode current = root;
        while (true) {
            if (value == current.getValue()) {
                return false;
            }
            if (value < current.getValue()) {
                if (current.getLeft() == null) {
                    current.setLeft(new TreeNode(value));
                    size++;
                    return true;
                }
                current = current.getLeft();
            } else {
                if (current.getRight() == null) {
                    current.setRight(new TreeNode(value));
                    size++;
                    return true;
                }
                current = current.getRight();
            }
        }
    }

    /**
     * Checks whether {@code value} exists in the BST.
     *
     * @param value the integer to look up
     * @return {@code true} if found, {@code false} otherwise
     */
    public boolean search(int value) {
        TreeNode current = root;
        while (current != null) {
            if (value == current.getValue()) {
                return true;
            }
            current = value < current.getValue() ? current.getLeft() : current.getRight();
        }
        return false;
    }

    /**
     * Returns the minimum value in the BST.
     *
     * @throws NoSuchElementException if the tree is empty
     */
    public int findMin() {
        if (root == null) {
            throw new NoSuchElementException("BST is empty");
        }
        return findMinNode(root).getValue();
    }

    /**
     * Returns the maximum value in the BST.
     *
     * @throws NoSuchElementException if the tree is empty
     */
    public int findMax() {
        if (root == null) {
            throw new NoSuchElementException("BST is empty");
        }
        TreeNode current = root;
        while (current.getRight() != null) {
            current = current.getRight();
        }
        return current.getValue();
    }

    private TreeNode findMinNode(TreeNode node) {
        TreeNode current = node;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }

    /**
     * Deletes {@code value} from the BST if present, handling leaf, 1-child, and 2-child cases.
     *
     * @param value the integer to remove
     * @return {@code true} if deleted, {@code false} if not found
     */
    public boolean delete(int value) {
        boolean[] deleted = {false};
        root = deleteRecursive(root, value, deleted);
        if (deleted[0]) {
            size--;
        }
        return deleted[0];
    }

    private TreeNode deleteRecursive(TreeNode node, int value, boolean[] deleted) {
        if (node == null) {
            return null;
        }
        if (value < node.getValue()) {
            node.setLeft(deleteRecursive(node.getLeft(), value, deleted));
        } else if (value > node.getValue()) {
            node.setRight(deleteRecursive(node.getRight(), value, deleted));
        } else {
            deleted[0] = true;
            if (node.getLeft() == null && node.getRight() == null) {
                return null;
            }
            if (node.getLeft() == null) {
                return node.getRight();
            }
            if (node.getRight() == null) {
                return node.getLeft();
            }
            TreeNode successor = findMinNode(node.getRight());
            node.setValue(successor.getValue());
            boolean[] ignored = {false};
            node.setRight(deleteRecursive(node.getRight(), successor.getValue(), ignored));
        }
        return node;
    }

    /** Returns the height of the BST ({@code -1} if empty, {@code 0} for a single node). */
    public int height() {
        return height(root);
    }

    private int height(TreeNode node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
    }

    public List<Integer> preOrder() {
        List<Integer> result = new ArrayList<>();
        preOrder(root, result);
        return result;
    }

    private void preOrder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        result.add(node.getValue());
        preOrder(node.getLeft(), result);
        preOrder(node.getRight(), result);
    }

    public List<Integer> inOrder() {
        List<Integer> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inOrder(node.getLeft(), result);
        result.add(node.getValue());
        inOrder(node.getRight(), result);
    }

    public List<Integer> postOrder() {
        List<Integer> result = new ArrayList<>();
        postOrder(root, result);
        return result;
    }

    private void postOrder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        postOrder(node.getLeft(), result);
        postOrder(node.getRight(), result);
        result.add(node.getValue());
    }

    public List<Integer> levelOrder() {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        LinkedQueue<TreeNode> queue = new LinkedQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode current = queue.dequeue();
            result.add(current.getValue());
            if (current.getLeft() != null) {
                queue.enqueue(current.getLeft());
            }
            if (current.getRight() != null) {
                queue.enqueue(current.getRight());
            }
        }
        return result;
    }

    public void printPreOrder() {
        System.out.println("PreOrder   : " + preOrder());
    }

    public void printInOrder() {
        System.out.println("InOrder    : " + inOrder());
    }

    public void printPostOrder() {
        System.out.println("PostOrder  : " + postOrder());
    }

    public void printLevelOrder() {
        System.out.println("LevelOrder : " + levelOrder());
    }
}
