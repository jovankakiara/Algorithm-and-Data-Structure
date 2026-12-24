package algodat.sorting;

import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * 3-way Quick Sort implementation for any {@link LinkedList} subclass.
 * Partitions nodes into less-than, equal-to, and greater-than sublists for efficient handling
 * of duplicate keys and restores doubly-linked and circular invariants.
 */
public final class QuickSort {

    private QuickSort() {
    }

    /**
     * Sorts the given linked list in ascending order using 3-way Quick Sort.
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

        Pair<T> result = quickSort(list.getHead());
        Node<T> newHead = result.head();
        Node<T> newTail = result.tail();

        list.setHead(newHead);
        list.setTail(newTail);
        restoreLinks(list, newHead, newTail);
    }

    private record Pair<T>(Node<T> head, Node<T> tail) {
    }

    private static <T extends Comparable<? super T>> Pair<T> quickSort(Node<T> head) {
        if (head == null || head.getNext() == null) {
            return new Pair<>(head, head);
        }

        T pivotValue = head.getValue();
        Node<T> lessHead = null, lessTail = null;
        Node<T> eqHead = null, eqTail = null;
        Node<T> greaterHead = null, greaterTail = null;

        Node<T> current = head;
        while (current != null) {
            Node<T> next = current.getNext();
            current.setNext(null);

            int cmp = current.getValue().compareTo(pivotValue);
            if (cmp < 0) {
                if (lessHead == null) {
                    lessHead = lessTail = current;
                } else {
                    lessTail.setNext(current);
                    lessTail = current;
                }
            } else if (cmp == 0) {
                if (eqHead == null) {
                    eqHead = eqTail = current;
                } else {
                    eqTail.setNext(current);
                    eqTail = current;
                }
            } else {
                if (greaterHead == null) {
                    greaterHead = greaterTail = current;
                } else {
                    greaterTail.setNext(current);
                    greaterTail = current;
                }
            }
            current = next;
        }

        Pair<T> lessSorted = quickSort(lessHead);
        Pair<T> greaterSorted = quickSort(greaterHead);

        Node<T> combinedHead;
        Node<T> combinedTail;

        if (lessSorted.head() != null) {
            combinedHead = lessSorted.head();
            lessSorted.tail().setNext(eqHead);
        } else {
            combinedHead = eqHead;
        }

        if (greaterSorted.head() != null) {
            eqTail.setNext(greaterSorted.head());
            combinedTail = greaterSorted.tail();
        } else {
            combinedTail = eqTail;
        }

        return new Pair<>(combinedHead, combinedTail);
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
