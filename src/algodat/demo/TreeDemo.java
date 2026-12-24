package algodat.demo;

import algodat.tree.BinarySearchTree;
import algodat.tree.BinaryTree;
import algodat.tree.HeapTree;
import java.util.Arrays;
import java.util.List;

/**
 * Demonstrates {@link BinaryTree}, {@link BinarySearchTree} (including leaf, 1-child, and
 * 2-child deletions), and {@link HeapTree} (Max-Heap with original dataset from {@code Main (2).java}
 * plus Min-Heap with O(n) {@code buildHeap}).
 */
public class TreeDemo {

    private static void verify(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("TreeDemo check failed: " + message);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. BinaryTree (Level-Order Insert + 4 Traversals) ===");
        BinaryTree bt = new BinaryTree();
        for (int v : new int[]{1, 2, 3, 4, 5, 6, 7}) {
            bt.insert(v);
        }
        verify(bt.size() == 7 && bt.height() == 2, "BT size/height");
        verify(bt.levelOrder().equals(List.of(1, 2, 3, 4, 5, 6, 7)), "BT levelOrder");
        verify(bt.inOrder().equals(List.of(4, 2, 5, 1, 6, 3, 7)), "BT inOrder");
        bt.printPreOrder();
        bt.printInOrder();
        bt.printPostOrder();
        bt.printLevelOrder();

        System.out.println("\n=== 2. BinarySearchTree (CRUD + All 3 Deletion Cases) ===");
        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80, 35, 65}) {
            verify(bst.insert(v), "BST insert " + v);
        }
        verify(!bst.insert(50), "BST duplicate ignored");
        verify(bst.search(65) && !bst.search(99), "BST search");
        verify(bst.findMin() == 20 && bst.findMax() == 80, "BST min/max");
        bst.printPreOrder();
        bst.printInOrder();
        bst.printPostOrder();
        bst.printLevelOrder();

        // Leaf deletion (20)
        verify(bst.delete(20) && !bst.search(20), "BST delete leaf 20");
        // 1-child deletion (40 has left child 35)
        verify(bst.delete(40) && !bst.search(40) && bst.search(35), "BST delete 1-child 40");
        // 2-children deletion (50 root replaced by successor 60)
        verify(bst.delete(50) && !bst.search(50), "BST delete 2-children 50");
        List<Integer> expectedInOrder = List.of(30, 35, 60, 65, 70, 80);
        verify(bst.inOrder().equals(expectedInOrder), "BST inOrder after deletions: " + bst.inOrder());
        verify(bst.size() == 6 && !bst.delete(999), "BST size/missing delete");
        System.out.println("After deleting leaf(20), 1-child(40), 2-child(50):");
        bst.printInOrder();
        bst.printLevelOrder();

        System.out.println("\n=== 3. HeapTree MAX-Heap (Original Repository Dataset) ===");
        HeapTree maxHeap = new HeapTree(HeapTree.HeapType.MAX);
        int[] numbers = {20, 5, 15, 30, 10, 25, 40, 8};
        System.out.println("Inserting: " + Arrays.toString(numbers));
        for (int n : numbers) {
            maxHeap.insert(n);
        }
        verify(maxHeap.peek() == 40, "MaxHeap peek == 40");
        maxHeap.printPreOrder();
        maxHeap.printInOrder();
        maxHeap.printPostOrder();
        maxHeap.printLevelOrder();

        int[] sorted = maxHeap.heapSort();
        verify(Arrays.equals(sorted, new int[]{5, 8, 10, 15, 20, 25, 30, 40}), "MaxHeap heapSort");
        verify(maxHeap.size() == 8, "heapSort must be non-destructive");
        System.out.println("HeapSort   : " + Arrays.toString(sorted));
        verify(maxHeap.extractRoot() == 40 && maxHeap.peek() == 30, "MaxHeap extractRoot");

        System.out.println("\n=== 4. HeapTree MIN-Heap (O(n) buildHeap) ===");
        HeapTree minHeap = new HeapTree(HeapTree.HeapType.MIN);
        minHeap.buildHeap(new int[]{42, 17, 9, 25, 3, 12, 8});
        verify(minHeap.peek() == 3, "MinHeap peek == 3");
        minHeap.printLevelOrder();
        minHeap.printInOrder();
        verify(minHeap.extractRoot() == 3 && minHeap.extractRoot() == 8 && minHeap.extractRoot() == 9,
                "MinHeap extractRoot ordering");
        System.out.println("MinHeap buildHeap & extractRoot: OK (next root = " + minHeap.peek() + ")");
    }
}
