package algodat.demo;

import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import java.util.List;

/**
 * Demonstrates {@link Graph} (all 4 combinations + strict {@code addEdge} validation),
 * {@link CycleDetection}, {@link MST} (Kruskal & Prim), and {@link Dijkstra}.
 */
public class GraphDemo {

    private static void verify(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("GraphDemo check failed: " + message);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Graph Variants & Strict addEdge Validation ===");
        Graph unweightedDir = new Graph(3, true, false);
        unweightedDir.addEdge(0, 1);
        unweightedDir.addEdge(1, 2);
        Graph weightedDir = new Graph(3, true, true);
        weightedDir.addEdge(0, 1, 5);
        Graph unweightedUndir = new Graph(3, false, false);
        unweightedUndir.addEdge(0, 1);
        Graph weightedUndir = new Graph(3, false, true);
        weightedUndir.addEdge(0, 1, 7);

        try {
            weightedDir.addEdge(0, 2);
            throw new AssertionError("Expected UnsupportedOperationException for weighted graph");
        } catch (UnsupportedOperationException ex) {
            System.out.println("  [OK] Weighted graph rejects 2-arg addEdge -> " + ex.getMessage());
        }
        try {
            unweightedUndir.addEdge(1, 2, 4);
            throw new AssertionError("Expected UnsupportedOperationException for unweighted graph");
        } catch (UnsupportedOperationException ex) {
            System.out.println("  [OK] Unweighted graph rejects 3-arg addEdge -> " + ex.getMessage());
        }
        verify(unweightedUndir.getEdges().size() == 1 && unweightedUndir.getNeighbors(1).size() == 1,
                "Undirected edge list stores unique edge and mirrors adjacency list");

        System.out.println("\n=== 2. Cycle Detection (Directed & Undirected Edge Cases) ===");
        Graph dag = new Graph(4, true, false);
        dag.addEdge(0, 1);
        dag.addEdge(0, 2);
        dag.addEdge(1, 3);
        dag.addEdge(2, 3);
        verify(!CycleDetection.hasCycle(dag), "DAG should be acyclic");

        Graph dirCycle = new Graph(3, true, false);
        dirCycle.addEdge(0, 1);
        dirCycle.addEdge(1, 2);
        dirCycle.addEdge(2, 0);
        verify(CycleDetection.hasCycle(dirCycle), "Directed cycle not detected");

        Graph tree = new Graph(4, false, false);
        tree.addEdge(0, 1);
        tree.addEdge(1, 2);
        tree.addEdge(1, 3);
        verify(!CycleDetection.hasCycle(tree), "Undirected tree should be acyclic");

        Graph undirCycle = new Graph(3, false, false);
        undirCycle.addEdge(0, 1);
        undirCycle.addEdge(1, 2);
        undirCycle.addEdge(2, 0);
        verify(CycleDetection.hasCycle(undirCycle), "Undirected triangle cycle not detected");

        Graph selfLoop = new Graph(2, false, false);
        selfLoop.addEdge(0, 0);
        verify(CycleDetection.hasCycle(selfLoop), "Undirected self-loop not detected");

        Graph parallelEdge = new Graph(2, false, false);
        parallelEdge.addEdge(0, 1);
        parallelEdge.addEdge(0, 1);
        verify(CycleDetection.hasCycle(parallelEdge), "Undirected parallel edges not detected");

        System.out.println("  DAG cycle?              " + CycleDetection.hasCycle(dag));
        System.out.println("  Directed cycle?         " + CycleDetection.hasCycle(dirCycle));
        System.out.println("  Undirected tree cycle?  " + CycleDetection.hasCycle(tree));
        System.out.println("  Undirected 3-cycle?     " + CycleDetection.hasCycle(undirCycle));
        System.out.println("  Undirected self-loop?   " + CycleDetection.hasCycle(selfLoop));
        System.out.println("  Undirected parallel?    " + CycleDetection.hasCycle(parallelEdge));

        System.out.println("\n=== 3. Minimum Spanning Tree (Kruskal vs Prim) ===");
        Graph mstGraph = new Graph(6, false, true);
        mstGraph.addEdge(0, 1, 4);
        mstGraph.addEdge(0, 2, 3);
        mstGraph.addEdge(1, 2, 1);
        mstGraph.addEdge(1, 3, 2);
        mstGraph.addEdge(2, 3, 4);
        mstGraph.addEdge(3, 4, 2);
        mstGraph.addEdge(4, 5, 6);
        mstGraph.addEdge(3, 5, 5);
        mstGraph.printGraph();

        List<Edge> kruskalMst = MST.kruskal(mstGraph);
        List<Edge> primMst = MST.prim(mstGraph, 0);
        int kw = MST.totalWeight(kruskalMst);
        int pw = MST.totalWeight(primMst);
        verify(kruskalMst.size() == 5 && primMst.size() == 5, "MST edge count should be V-1=5");
        verify(kw == pw && kw == 13, "Kruskal weight (" + kw + ") must equal Prim weight (" + pw + ") == 13");
        MST.printMST("Kruskal", kruskalMst);
        MST.printMST("Prim", primMst);

        System.out.println("\n=== 4. Dijkstra Shortest Paths ===");
        Graph spGraph = new Graph(6, true, true);
        spGraph.addEdge(0, 1, 4);
        spGraph.addEdge(0, 2, 2);
        spGraph.addEdge(1, 2, 5);
        spGraph.addEdge(1, 3, 10);
        spGraph.addEdge(2, 4, 3);
        spGraph.addEdge(4, 3, 4);
        spGraph.addEdge(3, 1, 1);
        // vertex 5 intentionally unreachable

        Dijkstra.Result result = Dijkstra.shortestPaths(spGraph, 0);
        result.printShortestPaths();
        verify(result.getDistanceTo(3) == 9, "Expected dist(0->3) == 9");
        verify(result.getPathTo(3).equals(List.of(0, 2, 4, 3)), "Expected path [0, 2, 4, 3]");
        verify(result.getDistanceTo(5) == Integer.MAX_VALUE && result.getPathTo(5).isEmpty(),
                "Vertex 5 must be unreachable");

        Graph negGraph = new Graph(2, true, true);
        negGraph.addEdge(0, 1, -3);
        try {
            Dijkstra.shortestPaths(negGraph, 0);
            throw new AssertionError("Expected IllegalArgumentException for negative edge weight");
        } catch (IllegalArgumentException ex) {
            System.out.println("  [OK] Negative-weight guard -> " + ex.getMessage());
        }
    }
}
