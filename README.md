**[ Home ]** | [Linked List](docs/LINKED_LIST.md) | [Sorting](docs/SORTING.md) | [Stack](docs/STACK.md) | [Queue](docs/QUEUE.md) | [Tree](docs/TREE.md) | [Graph](docs/GRAPH.md) | [Technical Report](docs/TECHNICAL_REPORT.md)

---

# Algodat — Java 17+ Algorithms & Data Structures Library

![Java 17+](https://img.shields.io/badge/Java-17%2B-007396?style=flat-square&logo=openjdk&logoColor=white)
![Dependencies](https://img.shields.io/badge/Dependencies-Zero-2EA44F?style=flat-square)
![Modules](https://img.shields.io/badge/Packages-8-0969DA?style=flat-square)
![Build](https://img.shields.io/badge/Compiler-%2DXlint%3Aall%20%2DWerror-success?style=flat-square)

**Algodat** is a zero-dependency, cleanly packaged Java 17+ library implementing core linear, hierarchical, sorting, and graph algorithms and data structures. All legacy unpackaged classes (`SingleLinkedList`, `Student`/`FinanceDepartment`, `Expression`, `HeapTree`) were preserved, upgraded to generic ADTs, and organized under `src/algodat/` with full API documentation and automated verification demos.

---

## Module Index

| Package | Classes | Documentation | Demo Runner |
| --- | --- | --- | --- |
| `algodat.linkedlist` | `Node`, `DoubleNode`, `LinkedList`, `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList` | [LINKED_LIST.md](docs/LINKED_LIST.md) | `algodat.demo.LinkedListDemo` |
| `algodat.sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort` | [SORTING.md](docs/SORTING.md) | `algodat.demo.SortingDemo` |
| `algodat.stack` | `Stack`, `LinkedStack`, `InfixToPostfix` | [STACK.md](docs/STACK.md) | `algodat.demo.StackDemo` |
| `algodat.queue` | `Queue`, `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` | [QUEUE.md](docs/QUEUE.md) | `algodat.demo.QueueDemo` |
| `algodat.tree` | `TreeNode`, `BinaryTree`, `BinarySearchTree`, `HeapTree` | [TREE.md](docs/TREE.md) | `algodat.demo.TreeDemo` |
| `algodat.graph` | `Edge`, `Graph`, `CycleDetection`, `MST`, `Dijkstra` | [GRAPH.md](docs/GRAPH.md) | `algodat.demo.GraphDemo` |
| `algodat.oop` | `Student`, `RegularStudent`, `ScholarshipStudent`, `TransferStudent`, `FinanceDepartment`, `StudentList` | [TECHNICAL_REPORT.md](docs/TECHNICAL_REPORT.md) | `algodat.demo.LinkedListDemo` |
| `algodat.demo` | `LinkedListDemo`, `SortingDemo`, `StackDemo`, `QueueDemo`, `TreeDemo`, `GraphDemo`, `AllDemos` | [TECHNICAL_REPORT.md](docs/TECHNICAL_REPORT.md) | `algodat.demo.AllDemos` |

---

## Directory Structure

```text
.
├── .gitignore
├── README.md
├── docs/
│   ├── LINKED_LIST.md
│   ├── SORTING.md
│   ├── STACK.md
│   ├── QUEUE.md
│   ├── TREE.md
│   ├── GRAPH.md
│   └── TECHNICAL_REPORT.md
└── src/
    └── algodat/
        ├── linkedlist/
        │   ├── Node.java
        │   ├── DoubleNode.java
        │   ├── LinkedList.java
        │   ├── SinglyLinkedList.java
        │   ├── CircularSinglyLinkedList.java
        │   ├── DoublyLinkedList.java
        │   └── CircularDoublyLinkedList.java
        ├── sorting/
        │   ├── BubbleSort.java
        │   ├── SelectionSort.java
        │   ├── InsertionSort.java
        │   ├── MergeSort.java
        │   └── QuickSort.java
        ├── stack/
        │   ├── Stack.java
        │   ├── LinkedStack.java
        │   └── InfixToPostfix.java
        ├── queue/
        │   ├── Queue.java
        │   ├── LinkedQueue.java
        │   ├── DoublyLinkedQueue.java
        │   ├── CircularArrayQueue.java
        │   ├── PriorityNode.java
        │   └── PriorityQueue.java
        ├── tree/
        │   ├── TreeNode.java
        │   ├── BinaryTree.java
        │   ├── BinarySearchTree.java
        │   └── HeapTree.java
        ├── graph/
        │   ├── Edge.java
        │   ├── Graph.java
        │   ├── CycleDetection.java
        │   ├── MST.java
        │   └── Dijkstra.java
        ├── oop/
        │   ├── Student.java
        │   ├── RegularStudent.java
        │   ├── ScholarshipStudent.java
        │   ├── TransferStudent.java
        │   ├── FinanceDepartment.java
        │   └── StudentList.java
        └── demo/
            ├── LinkedListDemo.java
            ├── SortingDemo.java
            ├── StackDemo.java
            ├── QueueDemo.java
            ├── TreeDemo.java
            ├── GraphDemo.java
            └── AllDemos.java
```

---

## Quick Start

### PowerShell (Windows)

```powershell
# Compile all sources to out/ with strict lint checks
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -Xlint:all -Werror -d out $files

# Run the complete demo suite
java -cp out algodat.demo.AllDemos

# Run a single module demo
java -cp out algodat.demo.GraphDemo

# Package into out/algodat.jar (no nested JAR)
jar cf out/algodat.jar -C out algodat

# Run directly from the packaged JAR
java -cp out/algodat.jar algodat.demo.GraphDemo
```

### Bash (Linux / macOS)

```bash
# Compile all sources to out/ with strict lint checks
javac -Xlint:all -Werror -d out $(find src -name "*.java")

# Run the complete demo suite
java -cp out algodat.demo.AllDemos

# Run a single module demo
java -cp out algodat.demo.GraphDemo

# Package into out/algodat.jar (no nested JAR)
jar cf out/algodat.jar -C out algodat

# Run directly from the packaged JAR
java -cp out/algodat.jar algodat.demo.GraphDemo
```

---

Prev: — | Home: **[ Home ]** | Next: [Linked List →](docs/LINKED_LIST.md)
