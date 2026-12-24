[Home](../README.md) | [Linked List](LINKED_LIST.md) | **[ Sorting ]** | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md)

---

# Module: `algodat.sorting`

Five comparison-based sorting algorithms implemented directly on the generic `LinkedList<T>` ADT. Every algorithm supports all four list topologies (`SinglyLinkedList`, `DoublyLinkedList`, `CircularSinglyLinkedList`, and `CircularDoublyLinkedList`) without breaking `head`, `tail`, `prev`, or circular links.

## Overview

| Class | Strategy | Mutation Approach | Circular & Doubly Safe |
| --- | --- | --- | --- |
| `BubbleSort` | Adjacent comparisons + early-exit flag | Value swap (length-bounded) | Yes |
| `SelectionSort` | Minimum scan per pass | Value swap (length-bounded) | Yes |
| `InsertionSort` | Sorted prefix with `sortedTail` fast path | Node relinking via `setHead`/`setTail` | Yes (detaches & restores) |
| `MergeSort` | Top-down divide-and-conquer + iterative merge | Node relinking via `setHead`/`setTail` | Yes (detaches & restores) |
| `QuickSort` | 3-way partition (`<`, `==`, `>`) | Node relinking via `setHead`/`setTail` | Yes (detaches & restores) |

## API Reference

All classes expose a private constructor and a single public static entry point:

| Class | Signature | Description |
| --- | --- | --- |
| `BubbleSort` | `public static <T extends Comparable<? super T>> void sort(LinkedList<T> list)` | Sorts in ascending order with early exit when a pass performs zero swaps. |
| `SelectionSort` | `public static <T extends Comparable<? super T>> void sort(LinkedList<T> list)` | Repeatedly locates the minimum remaining node and swaps its value into place. |
| `InsertionSort` | `public static <T extends Comparable<? super T>> void sort(LinkedList<T> list)` | Relinks nodes into a sorted chain; O(n) on already sorted lists via `sortedTail`. |
| `MergeSort` | `public static <T extends Comparable<? super T>> void sort(LinkedList<T> list)` | Splits via slow/fast pointers and merges sorted sublists iteratively. |
| `QuickSort` | `public static <T extends Comparable<? super T>> void sort(LinkedList<T> list)` | 3-way partitions nodes around the head pivot, handling duplicates efficiently. |

> **Cross-Package Link Restoration:** Relinking sorts (`InsertionSort`, `MergeSort`, `QuickSort`) temporarily break circular `tail.next`, perform sorting using `Node<T>` references, update the list via `setHead`/`setTail`, then restore `prev` pointers (when `isDoublyLinked()`) and circular wrap pointers (when `isCircular()`).

## Time & Space Complexity

| Algorithm | Best Case | Average Case | Worst Case | Extra Space | Stable |
| --- | --- | --- | --- | --- | --- |
| `BubbleSort` | O(n) | O(n²) | O(n²) | O(1) | Yes |
| `SelectionSort` | O(n²) | O(n²) | O(n²) | O(1) | No |
| `InsertionSort` | O(n) | O(n²) | O(n²) | O(1) | Yes |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(log n) stack | Yes |
| `QuickSort` (3-way) | O(n log n) | O(n log n) | O(n²) | O(log n)–O(n) stack | Yes |

## Usage Example

```java
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.sorting.MergeSort;

CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>();
for (int v : new int[]{42, 7, 19, 3, 25}) {
    list.append(v);
}
MergeSort.sort(list);
list.printList();    // [3 <-> 7 <-> 19 <-> 25 <-> 42 <-> (head)]
list.printReverse(); // [42 <-> 25 <-> 19 <-> 7 <-> 3 <-> (tail)]
```

## Run Demo

```powershell
# PowerShell
java -cp out algodat.demo.SortingDemo
```

```bash
# Bash
java -cp out algodat.demo.SortingDemo
```

---

[← Linked List](LINKED_LIST.md) | [Home](../README.md) | [Stack →](STACK.md)
