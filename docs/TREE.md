[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | **[ Tree ]** | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md)

---

# Module: `algodat.tree`

Hierarchical data structures for integer keys: general `BinaryTree` (level-order insertion), `BinarySearchTree` (ordered CRUD with all 3 deletion cases), and configurable dynamic-array `HeapTree` (upgraded from the legacy pointer-based `HeapTree.java`).

## Overview

| Class | Backing Structure | Ordering Property | Traversals |
| --- | --- | --- | --- |
| `TreeNode` | Object node (`value`, `left`, `right`) | — | — |
| `BinaryTree` | Linked `TreeNode` | Complete level-order insertion | Pre, In, Post, Level (`LinkedQueue`) |
| `BinarySearchTree` | Linked `TreeNode` | `left < node < right` (unique keys) | Pre, In (sorted), Post, Level |
| `HeapTree` | Dynamic `int[]` (2× resize) | Configurable `HeapType.MIN` / `HeapType.MAX` | Pre, In, Post, Level (index math) |

## API Reference

### `BinaryTree`

| Method | Return Type | Description |
| --- | --- | --- |
| `insert(int value)` | `void` | Inserts at the first open slot in level order using `LinkedQueue<TreeNode>`. |
| `getRoot()` / `size()` / `isEmpty()` / `height()` | `TreeNode` / `int` / `boolean` / `int` | Tree metadata (`height()` returns `-1` for empty). |
| `preOrder()` / `inOrder()` / `postOrder()` / `levelOrder()` | `List<Integer>` | Returns traversal sequence. |
| `printPreOrder()` / `printInOrder()` / `printPostOrder()` / `printLevelOrder()` | `void` | Prints formatted traversal output. |
| `clear()` | `void` | Empties the tree. |

### `BinarySearchTree`

| Method | Return Type | Description |
| --- | --- | --- |
| `insert(int value)` | `boolean` | Inserts unique key; returns `false` if duplicate. |
| `search(int value)` | `boolean` | Returns `true` if key exists. |
| `findMin()` / `findMax()` | `int` | Returns smallest/largest key; throws `NoSuchElementException` if empty. |
| `delete(int value)` | `boolean` | Removes leaf, 1-child, or 2-child (in-order successor) node. |
| `height()` / `size()` / `isEmpty()` / `getRoot()` / `clear()` | various | Metadata and lifecycle helpers. |
| `preOrder()` / `inOrder()` / `postOrder()` / `levelOrder()` (+ `print*`) | `List<Integer>` / `void` | Returns/prints all four traversals. |

### `HeapTree`

| Method | Return Type | Description |
| --- | --- | --- |
| `HeapTree()` / `HeapTree(HeapType)` / `HeapTree(HeapType, int)` | Constructor | Default `MAX`, configurable `MIN`/`MAX`, optional initial capacity. |
| `insert(int value)` | `void` | Appends and sifts up; doubles array capacity when full. |
| `peek()` | `int` | Returns root element without removing; throws if empty. |
| `extractRoot()` | `int` | Removes and returns root element via sift down; throws if empty. |
| `buildHeap(int[] array)` | `void` | Bottom-up Floyd's heapify in **O(n)** time. |
| `heapSort()` | `int[]` | Returns an ascending sorted copy **without mutating** the heap. |
| `preOrder()` / `inOrder()` / `postOrder()` / `levelOrder()` (+ `print*`) | `List<Integer>` / `void` | Returns/prints all four traversals using `2*i+1` / `2*i+2`. |
| `getType()` / `size()` / `isEmpty()` / `clear()` | various | Heap configuration and state inspection. |

## Time & Space Complexity

| Operation | `BinaryTree` | `BinarySearchTree` (avg / worst) | `HeapTree` |
| --- | --- | --- | --- |
| `insert` | O(n) | O(log n) / O(n) | O(log n) amortized |
| `search` | O(n) | O(log n) / O(n) | — |
| `findMin` / `findMax` | — | O(log n) / O(n) | `peek`: O(1) |
| `delete` / `extractRoot` | — | O(log n) / O(n) | O(log n) |
| `buildHeap` | — | — | **O(n)** |
| `heapSort` | — | — | O(n log n) |
| Traversals (4) | O(n) | O(n) | O(n) |
| Space | O(n) | O(n) | O(n) |

## Usage Example

```java
import algodat.tree.BinarySearchTree;
import algodat.tree.HeapTree;

BinarySearchTree bst = new BinarySearchTree();
for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
    bst.insert(v);
}
bst.delete(50);          // 2-child root deletion via in-order successor (60)
bst.printInOrder();      // [20, 30, 40, 60, 70, 80]

HeapTree minHeap = new HeapTree(HeapTree.HeapType.MIN);
minHeap.buildHeap(new int[]{42, 17, 9, 25, 3, 12, 8});
int min = minHeap.extractRoot(); // 3
```

## Run Demo

```powershell
# PowerShell
java -cp out algodat.demo.TreeDemo
```

```bash
# Bash
java -cp out algodat.demo.TreeDemo
```

---

[← Queue](QUEUE.md) | [Home](../README.md) | [Graph →](GRAPH.md)
