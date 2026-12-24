package algodat.sorting;

import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Insertion Sort implementation for any {@link LinkedList} subclass.
 * Relinks nodes directly with a {@code sortedTail} fast path for O(n) best-case performance
 * and restores doubly-linked and circular invariants via {@code setHead}/{@code setTail}.
 */
public final class InsertionSort {

    private InsertionSort() {
    }

    /**
     * Sorts the given linked list in ascending order using Insertion Sort.
     *
     * @param list the list to sort
     * @param <T>  comparable element type
     */
    public static <T extends Comparable<? super T>> void sort(LinkedList<T> list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }

        if (list.isCircular() && list.getTail() != null) {
            list.getTail().setNext(null);
        }

        Node<T> sortedHead = list.getHead();
        Node<T> sortedTail = sortedHead;
        Node<T> current = sortedHead.getNext();
        sortedHead.setNext(null);

        while (current != null) {
            Node<T> next = current.getNext();
            current.setNext(null);

            if (current.getValue().compareTo(sortedTail.getValue()) >= 0) {
                sortedTail.setNext(current);
                sortedTail = current;
            } else if (current.getValue().compareTo(sortedHead.getValue()) <= 0) {
                current.setNext(sortedHead);
                sortedHead = current;
            } else {
                Node<T> search = sortedHead;
                while (search.getNext() != null
                        && search.getNext().getValue().compareTo(current.getValue()) < 0) {
                    search = search.getNext();
                }
                current.setNext(search.getNext());
                search.setNext(current);
            }
            current = next;
        }

        list.setHead(sortedHead);
        list.setTail(sortedTail);
        restoreLinks(list, sortedHead, sortedTail);
    }

    private static <T> void restoreLinks(LinkedList<T> list, Node<T> head, Node<T> tail) {
        if (list.isDoublyLinked()) {
            DoubleNode<T> prev = null;
            Node<T> curr = head;
            while (curr != null) {
                DoubleNode<T> dCurr = (DoubleNode<T>) curr;
                dCurr.setPrev(prev);
                prev = dCurr;
                curr = dCurr.getNext();
            }
        }
        if (list.isCircular()) {
            tail.setNext(head);
            if (list.isDoublyLinked()) {
                ((DoubleNode<T>) head).setPrev((DoubleNode<T>) tail);
            }
        }
    }
}
