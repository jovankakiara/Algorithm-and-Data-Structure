package algodat.demo;

import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.BubbleSort;
import algodat.sorting.InsertionSort;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;
import algodat.sorting.SelectionSort;
import java.util.function.Consumer;

/**
 * Demonstrates all five linked-list sorting algorithms across all four {@link LinkedList}
 * implementations and verifies sorted order and structural invariants.
 */
public class SortingDemo {

    private static final int[] SAMPLE_DATA = {42, 7, 19, 7, 3, 88, 25, 19, 1, 50};

    private static void verify(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("SortingDemo check failed: " + message);
        }
    }

    private static void populate(LinkedList<Integer> list, int[] values) {
        for (int v : values) {
            list.append(v);
        }
    }

    private static void assertSortedAndValid(LinkedList<Integer> list, String label) {
        int n = list.getLength();
        for (int i = 1; i < n; i++) {
            verify(list.get(i - 1) <= list.get(i), label + " not sorted at index " + i);
        }
        if (n > 0) {
            if (list.isCircular()) {
                verify(list.getTail().getNext() == list.getHead(), label + " lost tail.next == head");
            } else {
                verify(list.getTail().getNext() == null, label + " tail.next should be null");
            }
            if (list.isDoublyLinked()) {
                DoubleNode<Integer> head = (DoubleNode<Integer>) list.getHead();
                DoubleNode<Integer> tail = (DoubleNode<Integer>) list.getTail();
                if (list.isCircular()) {
                    verify(head.getPrev() == tail, label + " lost head.prev == tail");
                } else {
                    verify(head.getPrev() == null, label + " head.prev should be null");
                }
                // Walk forward & backward checking every prev/next link
                Node<Integer> curr = head;
                for (int i = 0; i < n - 1; i++) {
                    DoubleNode<Integer> dCurr = (DoubleNode<Integer>) curr;
                    DoubleNode<Integer> dNext = dCurr.getNext();
                    verify(dNext != null && dNext.getPrev() == dCurr, label + " broken prev link at " + i);
                    curr = dNext;
                }
                verify(curr == tail, label + " tail mismatch after walk");
            }
        }
    }

    private static void runAlgorithm(String name, Consumer<LinkedList<Integer>> sorter) {
        System.out.println("\n--- " + name + " ---");

        SinglyLinkedList<Integer> sll = new SinglyLinkedList<>();
        populate(sll, SAMPLE_DATA);
        System.out.println("  SLL before: " + sll);
        sorter.accept(sll);
        assertSortedAndValid(sll, name + "/SLL");
        System.out.println("  SLL after : " + sll);

        DoublyLinkedList<Integer> dll = new DoublyLinkedList<>();
        populate(dll, SAMPLE_DATA);
        sorter.accept(dll);
        assertSortedAndValid(dll, name + "/DLL");
        System.out.println("  DLL after : " + dll);

        CircularSinglyLinkedList<Integer> csll = new CircularSinglyLinkedList<>();
        populate(csll, SAMPLE_DATA);
        sorter.accept(csll);
        assertSortedAndValid(csll, name + "/CSLL");
        System.out.println("  CSLL after: " + csll);

        CircularDoublyLinkedList<Integer> cdll = new CircularDoublyLinkedList<>();
        populate(cdll, SAMPLE_DATA);
        sorter.accept(cdll);
        assertSortedAndValid(cdll, name + "/CDLL");
        System.out.println("  CDLL after: " + cdll);
    }

    public static void main(String[] args) {
        System.out.println("=== Sorting Algorithms Across All 4 LinkedList Types ===");
        runAlgorithm("BubbleSort", BubbleSort::sort);
        runAlgorithm("SelectionSort", SelectionSort::sort);
        runAlgorithm("InsertionSort", InsertionSort::sort);
        runAlgorithm("MergeSort", MergeSort::sort);
        runAlgorithm("QuickSort", QuickSort::sort);
        System.out.println("\nAll 5 sorting algorithms x 4 list types verified (sorted + pointer invariants OK).");
    }
}
