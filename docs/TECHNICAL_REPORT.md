[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | **[ Technical Report ]**

---

# Technical Report — Algodat Library Upgrade

## 1. Repository Audit & Upgrade Summary

| Area | Original Repository State | Upgraded Algodat State |
| --- | --- | --- |
| Structure | 11 unpackaged `.java` files in root; no `.gitignore`, no `docs/`, no `README.md` | Packaged under `src/algodat/` (8 packages, 43 Java source files) + `.gitignore` + tabbed `README.md` and `docs/*.md` |
| Duplicate Entry Points | 3 conflicting `Main` classes (`Main.java`, `Main (1).java`, `Main (2).java`) | Consolidated into `algodat.demo.*` + `AllDemos` runner (non-interactive, assertion-checked) |
| Linked Lists | Hardcoded `SingleLinkedList` for `Student` only (no `tail`, no `get`/`set`) | Generic `LinkedList<T>` ADT + `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList` |
| OOP Domain | `Student`, subclasses, `FinanceDepartment`, `StudentList` mixed in `Main.java` | Preserved cleanly under `algodat.oop`, refactored onto `SinglyLinkedList<Student>` |
| Sorting | Missing | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort` working across all 4 list variants |
| Stack | Separate primitive `StackOp` (`char`) and `StackNum` (`double`) + `Expression` | Generic `Stack<T>` + `LinkedStack<T>` + `InfixToPostfix` with strict exception handling |
| Queue | Ad-hoc `MyQueue`/`QueueNode` for tree nodes only | Generic `Queue<T>` + `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` |
| Tree | Pointer-based Max-Heap only (`O(n)` BFS insert/remove) | `TreeNode`, `BinaryTree`, `BinarySearchTree` (all 3 delete cases), dynamic-array Min/Max `HeapTree` (`O(n)` `buildHeap`) |
| Graph | Missing | `Edge`, `Graph` (4 modes + strict overloads), `CycleDetection`, `MST` (Kruskal & Prim), `Dijkstra` |

---

## 2. ADT & Library Design

Algodat follows strict separation of concerns, Java 17 generics, and zero external dependencies. Cross-package reuse is achieved through shared ADTs (`LinkedList<T>`, `Stack<T>`, `Queue<T>`) and explicit structural flags (`isCircular()`, `isDoublyLinked()`, `setHead()`, `setTail()`).

```mermaid
flowchart TD
    OOP["algodat.oop (Student, StudentList)"] --> LL["algodat.linkedlist (Node, DoubleNode, LinkedList, 4 Lists)"]
    SORT["algodat.sorting (Bubble, Selection, Insertion, Merge, Quick)"] --> LL
    STACK["algodat.stack (Stack, LinkedStack, InfixToPostfix)"] --> LL
    QUEUE["algodat.queue (Queue, LinkedQueue, DoublyLinkedQueue, CircularArrayQueue, PriorityQueue)"] --> LL
    TREE["algodat.tree (TreeNode, BinaryTree, BST, HeapTree)"] --> QUEUE
    GRAPH["algodat.graph (Edge, Graph, CycleDetection, MST, Dijkstra)"]
    DEMO["algodat.demo (6 Module Demos + AllDemos)"] --> LL
    DEMO --> OOP
    DEMO --> SORT
    DEMO --> STACK
    DEMO --> QUEUE
    DEMO --> TREE
    DEMO --> GRAPH
```

### Key Invariants Enforced

1. **Circular Lists:** `CircularSinglyLinkedList` maintains `tail.getNext() == head`; `CircularDoublyLinkedList` maintains both `tail.getNext() == head` and `head.getPrev() == tail` across every constructor, insertion, removal, and sort.
2. **Cross-Package Sorting:** Relinking sorts (`InsertionSort`, `MergeSort`, `QuickSort`) detach circular links before sorting, update via `setHead`/`setTail`, and restore `prev` and circular wrap pointers afterward.
3. **Graph Strictness:** `Graph` enforces matching `addEdge` overloads (throwing `UnsupportedOperationException` on mismatch), stores unique edges for Kruskal alongside mirrored adjacency lists, detects undirected self-loops and parallel edges by skipping only the first parent edge per DFS frame, and guards Dijkstra against negative edge weights and integer overflow.

---

## 3. Big-O Complexity Summary Matrix

| Module / Component | Primary Operation(s) | Best | Average | Worst | Space |
| --- | --- | --- | --- | --- | --- |
| `SinglyLinkedList` | `prepend` / `append` / `removeFirst` | O(1) | O(1) | O(1) | O(1) |
| `SinglyLinkedList` | `removeLast` / `get` / `insert` / `remove` | O(1) | O(n) | O(n) | O(1) |
| `CircularSinglyLinkedList` | `prepend` / `append` / `removeFirst` | O(1) | O(1) | O(1) | O(1) |
| `DoublyLinkedList` | `prepend` / `append` / `removeFirst` / `removeLast` | O(1) | O(1) | O(1) | O(1) |
| `DoublyLinkedList` | `get` / `set` / `insert` / `remove` (mid) | O(1) | O(n/2) | O(n/2) | O(1) |
| `CircularDoublyLinkedList` | head/tail ops / mid ops | O(1) | O(n/2) | O(n/2) | O(1) |
| `BubbleSort` | `sort(LinkedList)` | O(n) | O(n²) | O(n²) | O(1) |
| `SelectionSort` | `sort(LinkedList)` | O(n²) | O(n²) | O(n²) | O(1) |
| `InsertionSort` | `sort(LinkedList)` | O(n) | O(n²) | O(n²) | O(1) |
| `MergeSort` | `sort(LinkedList)` | O(n log n) | O(n log n) | O(n log n) | O(log n) |
| `QuickSort` (3-way) | `sort(LinkedList)` | O(n log n) | O(n log n) | O(n²) | O(log n)–O(n) |
| `LinkedStack` | `push` / `pop` / `peek` | O(1) | O(1) | O(1) | O(1) |
| `InfixToPostfix` | `toPostfix` / `evaluatePostfix` | O(n) | O(n) | O(n) | O(n) |
| `LinkedQueue` / `DoublyLinkedQueue` | `enqueue` / `dequeue` / `peek` | O(1) | O(1) | O(1) | O(1) |
| `CircularArrayQueue` | `enqueue` / `dequeue` / `peek` | O(1) | O(1) | O(1) | O(capacity) |
| `PriorityQueue` | `enqueue` / `dequeue` / `peek` | O(1) / O(1) | O(n) / O(1) | O(n) / O(1) | O(n) |
| `BinaryTree` | `insert` (level-order) / traversals | O(1) / O(n) | O(n) | O(n) | O(n) |
| `BinarySearchTree` | `insert` / `search` / `delete` / `min` / `max` | O(log n) | O(log n) | O(n) | O(n) |
| `HeapTree` | `insert` / `extractRoot` / `peek` / `buildHeap` | O(1) | O(log n) / O(1) / O(n) | O(log n) / O(1) / O(n) | O(n) |
| `CycleDetection` | `hasCycle(Graph)` | O(V + E) | O(V + E) | O(V + E) | O(V) |
| `MST.kruskal` | `kruskal(Graph)` | O(E log E) | O(E log E) | O(E log E) | O(V + E) |
| `MST.prim` | `prim(Graph)` | O((V + E) log V) | O((V + E) log V) | O((V + E) log V) | O(V + E) |
| `Dijkstra` | `shortestPaths(Graph, src)` | O((V + E) log V) | O((V + E) log V) | O((V + E) log V) | O(V + E) |

---

## 4. Testing & Evaluation

All checks are executed on OpenJDK `17.0.2` with strict lint enforcement (`-Xlint:all -Werror`) and runtime assertions inside each demo class:

| Verification Check | Command / Target | Result |
| --- | --- | --- |
| Strict Compilation | `javac -Xlint:all -Werror -d out src/**/*.java` | Verified in Phase 4 (0 errors, 0 warnings) |
| Full Demo Suite | `java -cp out algodat.demo.AllDemos` | Verified in Phase 4 (all assertions pass) |
| Linked List Invariants & OOP | `LinkedListDemo` | SLL, CSLL (`tail.next == head`), DLL, CDLL (both links), preserved `StudentList` billing |
| Sorting Matrix | `SortingDemo` | All 5 sorts × 4 list types = 20 verified runs (order + pointer links intact) |
| Stack & Expression Engine | `StackDemo` | Numeric (decimals, unary `-`, right-assoc `^`), symbolic, and 5 error guards |
| Queues & Palindrome Checker | `QueueDemo` | `LinkedQueue`, `DoublyLinkedQueue`, ring-buffer wrap-around, stable `PriorityQueue`, 5 palindrome checks |
| Trees & Heap | `TreeDemo` | `BinaryTree` (4 traversals), `BST` (leaf/1-child/2-child delete), Max-Heap (`heapSort` non-destructive), Min-Heap (`buildHeap`) |
| Graph Algorithms | `GraphDemo` | 4 graph variants, overload guards, 6 cycle tests (incl. self-loop & parallel), Kruskal == Prim (weight `13`), Dijkstra paths + unreachable + negative-weight guard |
| JAR Packaging & Execution | `jar cf out/algodat.jar -C out algodat` | Verified in Phase 4 (0 nested `.jar` entries, runs `GraphDemo` cleanly) |
| Doc Links & Hygiene | Automated PowerShell check | Verified in Phase 4 (0 broken relative links, 0 stray `.class` outside `out/`) |

---

## 5. Packaging Instructions

Compile to `out/` and archive **only** the `algodat` package tree so `out/algodat.jar` is never archived inside itself:

```powershell
# PowerShell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -Xlint:all -Werror -d out $files
jar cf out/algodat.jar -C out algodat
jar tf out/algodat.jar | Select-String '\.jar$'   # must return no matches
java -cp out/algodat.jar algodat.demo.AllDemos
```

```bash
# Bash
javac -Xlint:all -Werror -d out $(find src -name "*.java")
jar cf out/algodat.jar -C out algodat
jar tf out/algodat.jar | grep '\.jar$' || echo "OK: no nested JAR"
java -cp out/algodat.jar algodat.demo.AllDemos
```

---

[← Graph](GRAPH.md) | [Home](../README.md) | Next: —
