package algodat.sorting;

import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Top-down Merge Sort implementation for any {@link LinkedList} subclass.
 * Guarantees O(n log n) time complexity by splitting via slow/fast pointers and merging iteratively.
 */
public final class MergeSort {

    private MergeSort() {
    }

    /**
     * Sorts the given linked list in ascending order using Merge Sort.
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

        Node<T> newHead = mergeSort(list.getHead());
        Node<T> newTail = newHead;
        while (newTail.getNext() != null) {
            newTail = newTail.getNext();
        }

        list.setHead(newHead);
        list.setTail(newTail);
        restoreLinks(list, newHead, newTail);
    }

    private static <T extends Comparable<? super T>> Node<T> mergeSort(Node<T> head) {
        if (head == null || head.getNext() == null) {
            return head;
        }
        Node<T> middle = getMiddle(head);
        Node<T> rightHead = middle.getNext();
        middle.setNext(null);

        Node<T> left = mergeSort(head);
        Node<T> right = mergeSort(rightHead);
        return merge(left, right);
    }

    private static <T> Node<T> getMiddle(Node<T> head) {
        Node<T> slow = head;
        Node<T> fast = head.getNext();
        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        return slow;
    }

    private static <T extends Comparable<? super T>> Node<T> merge(Node<T> left, Node<T> right) {
        Node<T> dummy = new Node<>(null);
        Node<T> tail = dummy;

        while (left != null && right != null) {
            if (left.getValue().compareTo(right.getValue()) <= 0) {
                tail.setNext(left);
                left = left.getNext();
            } else {
                tail.setNext(right);
                right = right.getNext();
            }
            tail = tail.getNext();
        }
        tail.setNext(left != null ? left : right);
        return dummy.getNext();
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
