package algodat.graph;

/**
 * Cycle detection algorithms for both directed and undirected graphs.
 *
 * <ul>
 *   <li>Directed graphs: 3-state DFS ({@code UNVISITED}, {@code VISITING}, {@code VISITED}).</li>
 *   <li>Undirected graphs: parent-tracking DFS that detects self-loops and parallel edges.</li>
 * </ul>
 */
public final class CycleDetection {
    private static final int UNVISITED = 0;
    private static final int VISITING = 1;
    private static final int VISITED = 2;

    private CycleDetection() {
    }

    /**
     * Returns {@code true} if the given graph contains at least one cycle.
     *
     * @param graph the graph to inspect
     * @return {@code true} if cyclic, {@code false} if acyclic
     */
    public static boolean hasCycle(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null");
        }
        return graph.isDirected() ? hasCycleDirected(graph) : hasCycleUndirected(graph);
    }

    private static boolean hasCycleDirected(Graph graph) {
        int n = graph.getVertices();
        int[] state = new int[n];
        for (int v = 0; v < n; v++) {
            if (state[v] == UNVISITED && dfsDirected(graph, v, state)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsDirected(Graph graph, int current, int[] state) {
        state[current] = VISITING;
        for (Edge edge : graph.getNeighbors(current)) {
            int neighbor = edge.getDestination();
            if (state[neighbor] == VISITING) {
                return true;
            }
            if (state[neighbor] == UNVISITED && dfsDirected(graph, neighbor, state)) {
                return true;
            }
        }
        state[current] = VISITED;
        return false;
    }

    private static boolean hasCycleUndirected(Graph graph) {
        int n = graph.getVertices();
        boolean[] visited = new boolean[n];
        for (int v = 0; v < n; v++) {
            if (!visited[v] && dfsUndirected(graph, v, -1, visited)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsUndirected(Graph graph, int current, int parent, boolean[] visited) {
        visited[current] = true;
        boolean skippedParentEdge = false;

        for (Edge edge : graph.getNeighbors(current)) {
            int neighbor = edge.getDestination();
            if (neighbor == current) {
                return true; // self-loop
            }
            if (neighbor == parent && !skippedParentEdge) {
                skippedParentEdge = true;
                continue; // skip only the first edge back to parent so parallel edges are caught
            }
            if (visited[neighbor]) {
                return true;
            }
            if (dfsUndirected(graph, neighbor, current, visited)) {
                return true;
            }
        }
        return false;
    }
}
