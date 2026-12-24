[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | [Stack](STACK.md) | [Queue](QUEUE.md) | [Tree](TREE.md) | **[ Graph ]** | [Technical Report](TECHNICAL_REPORT.md)

---

# Module: `algodat.graph`

Graph representation and core graph algorithms supporting directed/undirected × weighted/unweighted graphs, cycle detection (including self-loops and parallel edges), Minimum Spanning Trees (Kruskal & Prim), and Dijkstra's shortest paths.

## Overview

| Class | Responsibility | Key Guarantees |
| --- | --- | --- |
| `Edge` | Immutable edge (`Comparable<Edge>`) | Orders by weight, then source, then destination |
| `Graph` | Adjacency list + unique edge list | Strict `addEdge` overload validation for weighted vs unweighted |
| `CycleDetection` | Directed & undirected cycle checks | 3-state DFS (directed); parent-tracking + self-loop + parallel-edge DFS (undirected) |
| `MST` | Minimum Spanning Tree algorithms | Kruskal (path-compressed union-by-rank DSU) & Prim (min-heap PQ); rejects directed graphs |
| `Dijkstra` | Single-source shortest paths | Negative-weight guard, stale PQ entry skip, overflow-safe relaxation, path reconstruction |

## API Reference

### `Edge` & `Graph`

| Method | Return Type | Description |
| --- | --- | --- |
| `Edge(int source, int destination, int weight)` | Constructor | Creates weighted edge (`Edge(src, dst)` defaults weight to `1`). |
| `getSource()` / `getDestination()` / `getWeight()` | `int` | Edge endpoint and weight getters. |
| `Graph(int vertices, boolean directed, boolean weighted)` | Constructor | Creates graph with `vertices > 0`. |
| `addEdge(int source, int destination)` | `void` | Adds unweighted edge; throws `UnsupportedOperationException` if weighted. |
| `addEdge(int source, int destination, int weight)` | `void` | Adds weighted edge; throws `UnsupportedOperationException` if unweighted. |
| `getNeighbors(int vertex)` / `getEdges()` | `List<Edge>` | Unmodifiable neighbor list / unique edge list. |
| `getVertices()` / `isDirected()` / `isWeighted()` / `printGraph()` | various | Graph metadata and formatted adjacency printout. |

### Algorithms

| Class | Method | Return Type | Description |
| --- | --- | --- | --- |
| `CycleDetection` | `hasCycle(Graph graph)` | `boolean` | Detects cycles in directed or undirected graphs (including self-loops and parallel edges). |
| `MST` | `kruskal(Graph graph)` | `List<Edge>` | Computes MST/MSF using sorted edges and internal Disjoint Set. |
| `MST` | `prim(Graph graph)` / `prim(Graph graph, int start)` | `List<Edge>` | Computes MST starting from vertex `0` or `start`. |
| `MST` | `totalWeight(List<Edge>)` / `printMST(String, List<Edge>)` | `int` / `void` | Sums weights or prints MST edges and total weight. |
| `Dijkstra` | `shortestPaths(Graph graph, int source)` | `Dijkstra.Result` | Computes shortest distances and predecessors; rejects negative weights. |
| `Dijkstra.Result` | `getDistanceTo(int)` / `getPathTo(int)` / `printShortestPaths()` | `int` / `List<Integer>` / `void` | Queries distance (`Integer.MAX_VALUE` if unreachable) and reconstructed path. |

## Time & Space Complexity

| Algorithm | Time Complexity | Space Complexity |
| --- | --- | --- |
| `Graph.addEdge` | O(1) amortized | O(1) |
| `CycleDetection.hasCycle` | O(V + E) | O(V) |
| `MST.kruskal` | O(E log E) | O(V + E) |
| `MST.prim` (min-heap) | O((V + E) log V) | O(V + E) |
| `Dijkstra.shortestPaths` (min-heap) | O((V + E) log V) | O(V + E) |

## Usage Example

```java
import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Graph;
import algodat.graph.MST;

Graph g = new Graph(6, false, true);
g.addEdge(0, 1, 4);
g.addEdge(0, 2, 3);
g.addEdge(1, 2, 1);
g.addEdge(1, 3, 2);
g.addEdge(2, 3, 4);
g.addEdge(3, 4, 2);
g.addEdge(4, 5, 6);
g.addEdge(3, 5, 5);

boolean cyclic = CycleDetection.hasCycle(g);     // true
int kw = MST.totalWeight(MST.kruskal(g));        // 13
int pw = MST.totalWeight(MST.prim(g, 0));        // 13
Dijkstra.Result sp = Dijkstra.shortestPaths(g, 0);
sp.printShortestPaths();
```

## Run Demo

```powershell
# PowerShell
java -cp out algodat.demo.GraphDemo
```

```bash
# Bash
java -cp out algodat.demo.GraphDemo
```

---

[← Tree](TREE.md) | [Home](../README.md) | [Technical Report →](TECHNICAL_REPORT.md)
