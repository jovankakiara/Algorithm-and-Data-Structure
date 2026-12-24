package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Selection Sort implementation for any {@link LinkedList} subclass.
 * Uses length-bounded scans and swaps node values.
 */
public final class SelectionSort {

    private SelectionSort() {
    }

    /**
     * Sorts the given linked list in ascending order using Selection Sort.
     *
     * @param list the list to sort
     * @param <T>  comparable element type
     */
    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }
        int n = list.getLength();
        Node<T> current = list.getHead();
        for (int i = 0; i < n - 1; i++) {
            Node<T> minNode = current;
            Node<T> runner = current.getNext();
            for (int j = i + 1; j < n; j++) {
                if (runner.getValue().compareTo(minNode.getValue()) < 0) {
                    minNode = runner;
                }
                runner = runner.getNext();
            }
            if (minNode != current) {
                T temp = current.getValue();
                current.setValue(minNode.getValue());
                minNode.setValue(temp);
            }
            current = current.getNext();
        }
    }
}
