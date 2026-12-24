[Home](../README.md) | **[ Linked List ]** | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md)

---

# Module: `algodat.linkedlist`

Generic linked-list ADT and four production implementations supporting linear, doubly-linked, and circular topologies. Also powers `algodat.stack.LinkedStack`, `algodat.queue.LinkedQueue`, `algodat.queue.DoublyLinkedQueue`, `algodat.sorting.*`, and `algodat.oop.StudentList`.

## Overview

| Class | Kind | Node Type | Circular Invariant | Bidirectional Access |
| --- | --- | --- | --- | --- |
| `Node<T>` | Class | — | — | No |
| `DoubleNode<T>` | Class (`extends Node<T>`) | — | — | Yes (`prev` / `next`) |
| `LinkedList<T>` | Abstract ADT | `Node<T>` | `isCircular()` flag | `isDoublyLinked()` flag |
| `SinglyLinkedList<T>` | Concrete | `Node<T>` | No (`tail.next == null`) | No |
| `CircularSinglyLinkedList<T>` | Concrete | `Node<T>` | `tail.next == head` | No (`do-while` traversal) |
| `DoublyLinkedList<T>` | Concrete | `DoubleNode<T>` | No (`head.prev == null`, `tail.next == null`) | Yes (`O(n/2)` `getNode`) |
| `CircularDoublyLinkedList<T>` | Concrete | `DoubleNode<T>` | `tail.next == head` & `head.prev == tail` | Yes (`O(n/2)` + `do-while`) |

## API Reference

### `Node<T>` & `DoubleNode<T>`

| Method | Return Type | Description |
| --- | --- | --- |
| `Node(T value)` | Constructor | Creates a node with `next = null`. |
| `getValue()` / `setValue(T)` | `T` / `void` | Reads or updates the stored value. |
| `getNext()` / `setNext(Node<T>)` | `Node<T>` / `void` | Reads or sets the next node (`DoubleNode` validates runtime type). |
| `DoubleNode(T value)` | Constructor | Creates a doubly linked node with `prev = next = null`. |
| `getPrev()` / `setPrev(DoubleNode<T>)` | `DoubleNode<T>` / `void` | Reads or sets the previous node link. |

### `LinkedList<T>` (Implemented by All 4 Subclasses)

| Method | Return Type | Description |
| --- | --- | --- |
| `getHead()` / `setHead(Node<T>)` | `Node<T>` / `void` | Direct head access/mutation (used by `algodat.sorting`). |
| `getTail()` / `setTail(Node<T>)` | `Node<T>` / `void` | Direct tail access/mutation (used by `algodat.sorting`). |
| `getLength()` / `isEmpty()` | `int` / `boolean` | Current element count and emptiness check. |
| `isCircular()` / `isDoublyLinked()` | `boolean` | Structural capability flags for generic algorithms. |
| `append(T value)` / `prepend(T value)` | `void` | Inserts at tail or head while preserving invariants. |
| `removeFirst()` / `removeLast()` | `T` | Removes head or tail; throws `NoSuchElementException` if empty. |
| `get(int index)` | `T` | Returns value at `index`; throws `IndexOutOfBoundsException` if invalid. |
| `set(int index, T value)` | `boolean` | Updates value at `index`; returns `false` if out of bounds. |
| `insert(int index, T value)` | `boolean` | Inserts at `0..length`; returns `false` if out of bounds. |
| `remove(int index)` | `T` | Removes at `index`; throws `IndexOutOfBoundsException` if invalid. |
| `removeByValue(T value)` | `boolean` | Removes first matching element via `indexOf` (`Objects.equals`). |
| `indexOf(T value)` | `int` | Zero-based index of first match, or `-1`. |
| `clear()` / `printList()` | `void` | Clears all elements or prints head-to-tail representation. |

### Subclass Extras

| Class | Method | Description |
| --- | --- | --- |
| `SinglyLinkedList<T>` | `reverse()` | Reverses node links in place (`O(n)` time, `O(1)` space). |
| `DoublyLinkedList<T>` | `printReverse()` | Prints elements from tail to head. |
| `CircularDoublyLinkedList<T>` | `printReverse()` | Prints elements backward from tail to head using `do-while`. |

## Time & Space Complexity

| Operation | `SinglyLinkedList` | `CircularSinglyLinkedList` | `DoublyLinkedList` | `CircularDoublyLinkedList` |
| --- | --- | --- | --- | --- |
| `prepend` | O(1) | O(1) | O(1) | O(1) |
| `append` | O(1) | O(1) | O(1) | O(1) |
| `removeFirst` | O(1) | O(1) | O(1) | O(1) |
| `removeLast` | O(n) | O(n) | O(1) | O(1) |
| `get` / `set` | O(n) | O(n) | O(n/2) | O(n/2) |
| `insert` / `remove` (middle) | O(n) | O(n) | O(n/2) | O(n/2) |
| `indexOf` / `removeByValue` | O(n) | O(n) | O(n) | O(n) |
| Auxiliary Space per Operation | O(1) | O(1) | O(1) | O(1) |

## Usage Example

```java
import algodat.linkedlist.CircularDoublyLinkedList;

CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>(20);
list.prepend(10);
list.append(40);
list.insert(2, 30);
list.set(0, 15);
list.printList();    // [15 <-> 20 <-> 30 <-> 40 <-> (head)]
list.printReverse(); // [40 <-> 30 <-> 20 <-> 15 <-> (tail)]
int removed = list.remove(1); // 20
```

## Run Demo

```powershell
# PowerShell
java -cp out algodat.demo.LinkedListDemo
```

```bash
# Bash
java -cp out algodat.demo.LinkedListDemo
```

---

[← Home](../README.md) | [Home](../README.md) | [Sorting →](SORTING.md)
