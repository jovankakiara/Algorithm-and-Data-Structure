package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Minimum Spanning Tree (MST) algorithms for undirected graphs:
 * Kruskal's algorithm (with path-compressed union-by-rank Disjoint Set)
 * and Prim's algorithm (with a min-heap priority queue).
 */
public final class MST {

    private MST() {
    }

    private static final class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        DisjointSet(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            return true;
        }
    }

    private static void validateUndirected(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null");
        }
        if (graph.isDirected()) {
            throw new IllegalArgumentException("MST requires an undirected graph");
        }
    }

    /**
     * Computes a Minimum Spanning Tree (or Forest if disconnected) using Kruskal's algorithm.
     */
    public static List<Edge> kruskal(Graph graph) {
        validateUndirected(graph);
        int n = graph.getVertices();
        List<Edge> sortedEdges = new ArrayList<>(graph.getEdges());
        Collections.sort(sortedEdges);

        DisjointSet dsu = new DisjointSet(n);
        List<Edge> mst = new ArrayList<>();

        for (Edge edge : sortedEdges) {
            if (edge.getSource() == edge.getDestination()) {
                continue;
            }
            if (dsu.union(edge.getSource(), edge.getDestination())) {
                mst.add(edge);
                if (mst.size() == n - 1) {
                    break;
                }
            }
        }
        return mst;
    }

    /**
     * Computes a Minimum Spanning Tree starting from vertex {@code 0} using Prim's algorithm.
     */
    public static List<Edge> prim(Graph graph) {
        return prim(graph, 0);
    }

    /**
     * Computes a Minimum Spanning Tree starting from {@code startVertex} using Prim's algorithm.
     */
    public static List<Edge> prim(Graph graph, int startVertex) {
        validateUndirected(graph);
        int n = graph.getVertices();
        if (startVertex < 0 || startVertex >= n) {
            throw new IndexOutOfBoundsException("Start vertex " + startVertex + " out of range");
        }

        boolean[] inMst = new boolean[n];
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        List<Edge> mst = new ArrayList<>();

        inMst[startVertex] = true;
        for (Edge edge : graph.getNeighbors(startVertex)) {
            if (edge.getDestination() != startVertex) {
                pq.offer(edge);
            }
        }

        while (!pq.isEmpty() && mst.size() < n - 1) {
            Edge current = pq.poll();
            int next = current.getDestination();
            if (inMst[next]) {
                continue;
            }
            inMst[next] = true;
            mst.add(current);
            for (Edge neighbor : graph.getNeighbors(next)) {
                if (!inMst[neighbor.getDestination()]) {
                    pq.offer(neighbor);
                }
            }
        }
        return mst;
    }

    /** Computes the sum of edge weights in the given MST edge list. */
    public static int totalWeight(List<Edge> mstEdges) {
        int total = 0;
        for (Edge edge : mstEdges) {
            total += edge.getWeight();
        }
        return total;
    }

    /** Prints the MST edges and total weight. */
    public static void printMST(String algorithmName, List<Edge> mstEdges) {
        System.out.println(algorithmName + " MST (total weight = " + totalWeight(mstEdges) + "):");
        for (Edge edge : mstEdges) {
            System.out.println("  " + edge);
        }
    }
}
