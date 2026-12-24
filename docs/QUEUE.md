[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | **[ Queue ]** | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md)

---

# Module: `algodat.queue`

Queue ADT interface and four concrete queue implementations covering unbounded FIFO, deque operations, bounded circular ring-buffers, and stable priority ordering. Replaces the legacy ad-hoc `MyQueue` / `QueueNode` classes.

## Overview

| Type | Kind | Backing Structure | Capacity | Special Capabilities |
| --- | --- | --- | --- | --- |
| `Queue<T>` | Interface | — | — | Standard FIFO contract |
| `LinkedQueue<T>` | Class (`implements Queue<T>`) | `SinglyLinkedList<T>` | Unbounded | O(1) FIFO; used by `BinaryTree`, `BST`, and Palindrome checker |
| `DoublyLinkedQueue<T>` | Class (`implements Queue<T>`) | `DoublyLinkedList<T>` | Unbounded | O(1) Deque (`enqueueFront`, `dequeueRear`, `peekRear`, `printReverse`) |
| `CircularArrayQueue<T>` | Class (`implements Queue<T>`) | `Object[]` ring buffer | Fixed (default 16) | Wrap-around indexing, `isFull()`, nulls dequeued slots |
| `PriorityNode<T>` | Class | — | — | Stores `value`, `priority` (smaller = higher), `next` |
| `PriorityQueue<T>` | Class | Sorted `PriorityNode<T>` chain | Unbounded | Lower-int priority dequeued first; FIFO stable on ties |

## API Reference

### `Queue<T>` (Implemented by `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`)

| Method | Return Type | Description |
| --- | --- | --- |
| `enqueue(T value)` | `void` | Adds element at the rear (`CircularArrayQueue` throws `IllegalStateException` if full). |
| `dequeue()` | `T` | Removes and returns front element; throws `NoSuchElementException` if empty. |
| `peek()` | `T` | Returns front element without removing it; throws `NoSuchElementException` if empty. |
| `isEmpty()` / `size()` | `boolean` / `int` | Emptiness check and current count. |
| `clear()` | `void` | Removes all elements. |

### Extended APIs

| Class | Method | Description |
| --- | --- | --- |
| `DoublyLinkedQueue<T>` | `enqueueFront(T)`, `dequeueRear()`, `peekRear()`, `printReverse()` | O(1) deque operations and reverse display. |
| `CircularArrayQueue<T>` | `CircularArrayQueue(int capacity)`, `isFull()`, `capacity()` | Configurable fixed-size ring buffer inspection. |
| `PriorityQueue<T>` | `enqueue(T value, int priority)`, `dequeue()`, `peek()`, `peekPriority()`, `printQueue()` | Stable min-priority linked-list queue. |

## Time & Space Complexity

| Operation | `LinkedQueue` | `DoublyLinkedQueue` | `CircularArrayQueue` | `PriorityQueue` |
| --- | --- | --- | --- | --- |
| `enqueue` | O(1) | O(1) | O(1) | O(n) |
| `dequeue` | O(1) | O(1) | O(1) | O(1) |
| `peek` | O(1) | O(1) | O(1) | O(1) |
| `enqueueFront` / `dequeueRear` / `peekRear` | — | O(1) | — | — |
| `isEmpty` / `size` | O(1) | O(1) | O(1) | O(1) |
| `clear` | O(1) | O(1) | O(capacity) | O(1) |
| Space | O(n) | O(n) | O(capacity) | O(n) |

## Usage Example

```java
import algodat.queue.CircularArrayQueue;
import algodat.queue.PriorityQueue;

CircularArrayQueue<Integer> ring = new CircularArrayQueue<>(3);
ring.enqueue(1);
ring.enqueue(2);
ring.enqueue(3);
ring.dequeue();  // 1
ring.enqueue(4); // wraps around to index 0

PriorityQueue<String> pq = new PriorityQueue<>();
pq.enqueue("Email", 3);
pq.enqueue("CriticalAlert", 1);
pq.enqueue("Hotfix", 1);
String first = pq.dequeue();  // "CriticalAlert"
String second = pq.dequeue(); // "Hotfix" (FIFO tie-break)
```

## Run Demo

```powershell
# PowerShell
java -cp out algodat.demo.QueueDemo
```

```bash
# Bash
java -cp out algodat.demo.QueueDemo
```

---

[← Stack](STACK.md) | [Home](../README.md) | [Tree →](TREE.md)
