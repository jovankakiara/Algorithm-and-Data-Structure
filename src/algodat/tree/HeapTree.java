package algodat.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Dynamic array-backed binary heap supporting both Min-Heap and Max-Heap configurations.
 * Upgraded from the original pointer-based {@code HeapTree} to achieve O(log n) insert/extract,
 * O(n) bottom-up {@code buildHeap}, non-destructive {@code heapSort}, and all four traversals.
 */
public class HeapTree {

    /** Heap ordering mode. */
    public enum HeapType {
        MIN,
        MAX
    }

    private static final int DEFAULT_CAPACITY = 16;

    private final HeapType type;
    private int[] data;
    private int size;

    /** Creates a Max-Heap with default initial capacity. */
    public HeapTree() {
        this(HeapType.MAX, DEFAULT_CAPACITY);
    }

    /** Creates a heap of the given {@link HeapType} with default initial capacity. */
    public HeapTree(HeapType type) {
        this(type, DEFAULT_CAPACITY);
    }

    /** Creates a heap of the given {@link HeapType} and initial capacity. */
    public HeapTree(HeapType type, int initialCapacity) {
        if (type == null) {
            throw new IllegalArgumentException("HeapType cannot be null");
        }
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive");
        }
        this.type = type;
        this.data = new int[initialCapacity];
        this.size = 0;
    }

    public HeapType getType() {
        return type;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        size = 0;
    }

    private boolean higherPriority(int a, int b) {
        return type == HeapType.MIN ? a < b : a > b;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) {
            return;
        }
        int newCapacity = Math.max(data.length * 2, minCapacity);
        data = Arrays.copyOf(data, newCapacity);
    }

    private void swap(int i, int j) {
        int tmp = data[i];
        data[i] = data[j];
        data[j] = tmp;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (higherPriority(data[index], data[parent])) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int best = index;

            if (left < size && higherPriority(data[left], data[best])) {
                best = left;
            }
            if (right < size && higherPriority(data[right], data[best])) {
                best = right;
            }
            if (best == index) {
                break;
            }
            swap(index, best);
            index = best;
        }
    }

    /** Inserts a value into the heap in O(log n) amortized time. */
    public void insert(int value) {
        ensureCapacity(size + 1);
        data[size] = value;
        siftUp(size);
        size++;
    }

    /** Returns the root value (minimum for MIN heap, maximum for MAX heap) in O(1) time. */
    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }
        return data[0];
    }

    /** Removes and returns the root value in O(log n) time. */
    public int extractRoot() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }
        int rootValue = data[0];
        size--;
        if (size > 0) {
            data[0] = data[size];
            siftDown(0);
        }
        return rootValue;
    }

    /**
     * Replaces the heap contents with {@code array} and heapifies in O(n) time
     * using bottom-up Floyd's algorithm.
     *
     * @param array source elements
     */
    public void buildHeap(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }
        data = Arrays.copyOf(array, Math.max(array.length, DEFAULT_CAPACITY));
        size = array.length;
        for (int i = size / 2 - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    /**
     * Returns a sorted ascending copy of the elements currently in this heap
     * without mutating the heap state.
     */
    public int[] heapSort() {
        HeapTree copy = new HeapTree(this.type, Math.max(this.size, 1));
        copy.data = Arrays.copyOf(this.data, Math.max(this.size, 1));
        copy.size = this.size;

        int[] result = new int[this.size];
        if (this.type == HeapType.MAX) {
            for (int i = result.length - 1; i >= 0; i--) {
                result[i] = copy.extractRoot();
            }
        } else {
            for (int i = 0; i < result.length; i++) {
                result[i] = copy.extractRoot();
            }
        }
        return result;
    }

    public List<Integer> preOrder() {
        List<Integer> result = new ArrayList<>(size);
        preOrder(0, result);
        return result;
    }

    private void preOrder(int index, List<Integer> result) {
        if (index >= size) {
            return;
        }
        result.add(data[index]);
        preOrder(2 * index + 1, result);
        preOrder(2 * index + 2, result);
    }

    public List<Integer> inOrder() {
        List<Integer> result = new ArrayList<>(size);
        inOrder(0, result);
        return result;
    }

    private void inOrder(int index, List<Integer> result) {
        if (index >= size) {
            return;
        }
        inOrder(2 * index + 1, result);
        result.add(data[index]);
        inOrder(2 * index + 2, result);
    }

    public List<Integer> postOrder() {
        List<Integer> result = new ArrayList<>(size);
        postOrder(0, result);
        return result;
    }

    private void postOrder(int index, List<Integer> result) {
        if (index >= size) {
            return;
        }
        postOrder(2 * index + 1, result);
        postOrder(2 * index + 2, result);
        result.add(data[index]);
    }

    public List<Integer> levelOrder() {
        List<Integer> result = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            result.add(data[i]);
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
