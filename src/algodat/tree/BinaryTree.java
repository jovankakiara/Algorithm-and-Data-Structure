package algodat.tree;

import algodat.queue.LinkedQueue;
import java.util.ArrayList;
import java.util.List;

/**
 * General binary tree supporting level-order insertion (using {@link LinkedQueue})
 * and all four standard traversals: pre-order, in-order, post-order, and level-order.
 */
public class BinaryTree {
    protected TreeNode root;
    protected int size;

    public BinaryTree() {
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
     * Inserts a value at the first available level-order position.
     *
     * @param value the integer value to insert
     */
    public void insert(int value) {
        TreeNode newNode = new TreeNode(value);
        if (root == null) {
            root = newNode;
            size = 1;
            return;
        }

        LinkedQueue<TreeNode> queue = new LinkedQueue<>();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.dequeue();
            if (current.getLeft() == null) {
                current.setLeft(newNode);
                size++;
                return;
            }
            queue.enqueue(current.getLeft());

            if (current.getRight() == null) {
                current.setRight(newNode);
                size++;
                return;
            }
            queue.enqueue(current.getRight());
        }
    }

    /**
     * Returns the height of the tree ({@code -1} for an empty tree, {@code 0} for a single node).
     */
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
