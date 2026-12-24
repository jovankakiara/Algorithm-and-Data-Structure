package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Bubble Sort implementation for any {@link LinkedList} subclass.
 * Uses length-bounded passes with an early-exit optimization.
 */
public final class BubbleSort {

    private BubbleSort() {
    }

    /**
     * Sorts the given linked list in ascending order using Bubble Sort.
     *
     * @param list the list to sort
     * @param <T>  comparable element type
     */
    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }
        int n = list.getLength();
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            Node<T> current = list.getHead();
            for (int j = 0; j < n - 1 - pass; j++) {
                Node<T> next = current.getNext();
                if (current.getValue().compareTo(next.getValue()) > 0) {
                    T temp = current.getValue();
                    current.setValue(next.getValue());
                    next.setValue(temp);
                    swapped = true;
                }
                current = next;
            }
            if (!swapped) {
                break;
            }
        }
    }
}
