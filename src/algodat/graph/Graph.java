package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Graph representation using both an adjacency list and a unique edge list.
 * Supports all four combinations of directed/undirected and weighted/unweighted graphs
 * with strict {@code addEdge} overload validation.
 */
public class Graph {
    private final int vertices;
    private final boolean directed;
    private final boolean weighted;
    private final List<List<Edge>> adjacencyList;
    private final List<Edge> edges;

    public Graph(int vertices, boolean directed, boolean weighted) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Number of vertices must be positive, got: " + vertices);
        }
        this.vertices = vertices;
        this.directed = directed;
        this.weighted = weighted;
        this.adjacencyList = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) {
            this.adjacencyList.add(new ArrayList<>());
        }
        this.edges = new ArrayList<>();
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= vertices) {
            throw new IndexOutOfBoundsException("Vertex " + v + " out of range [0, " + (vertices - 1) + "]");
        }
    }

    /**
     * Adds an unweighted edge (weight {@code 1}).
     *
     * @throws UnsupportedOperationException if this graph is configured as weighted
     */
    public void addEdge(int source, int destination) {
        if (weighted) {
            throw new UnsupportedOperationException(
                    "Graph is weighted; use addEdge(source, destination, weight)");
        }
        insertEdge(source, destination, 1);
    }

    /**
     * Adds a weighted edge.
     *
     * @throws UnsupportedOperationException if this graph is configured as unweighted
     */
    public void addEdge(int source, int destination, int weight) {
        if (!weighted) {
            throw new UnsupportedOperationException(
                    "Graph is unweighted; use addEdge(source, destination)");
        }
        insertEdge(source, destination, weight);
    }

    private void insertEdge(int source, int destination, int weight) {
        validateVertex(source);
        validateVertex(destination);

        Edge edge = new Edge(source, destination, weight);
        edges.add(edge);
        adjacencyList.get(source).add(edge);

        if (!directed && source != destination) {
            adjacencyList.get(destination).add(new Edge(destination, source, weight));
        }
    }

    public int getVertices() {
        return vertices;
    }

    public boolean isDirected() {
        return directed;
    }

    public boolean isWeighted() {
        return weighted;
    }

    public List<Edge> getNeighbors(int vertex) {
        validateVertex(vertex);
        return Collections.unmodifiableList(adjacencyList.get(vertex));
    }

    public List<Edge> getEdges() {
        return Collections.unmodifiableList(edges);
    }

    public void printGraph() {
        System.out.println("Graph(V=" + vertices
                + ", E=" + edges.size()
                + ", " + (directed ? "directed" : "undirected")
                + ", " + (weighted ? "weighted" : "unweighted") + ")");
        for (int v = 0; v < vertices; v++) {
            StringBuilder sb = new StringBuilder("  ").append(v).append(": ");
            List<Edge> neighbors = adjacencyList.get(v);
            for (int i = 0; i < neighbors.size(); i++) {
                Edge e = neighbors.get(i);
                sb.append(e.getDestination());
                if (weighted) {
                    sb.append("(w=").append(e.getWeight()).append(')');
                }
                if (i < neighbors.size() - 1) {
                    sb.append(", ");
                }
            }
            System.out.println(sb);
        }
    }
}
