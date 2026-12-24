package algodat.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Dijkstra's single-source shortest path algorithm using a min-heap priority queue.
 * Includes a negative-weight guard, stale-entry skipping, overflow-safe edge relaxation,
 * and path reconstruction.
 */
public final class Dijkstra {

    private Dijkstra() {
    }

    /** Holds shortest-path distances and predecessor pointers from a single source vertex. */
    public static class Result {
        private final int source;
        private final int[] distances;
        private final int[] predecessors;

        Result(int source, int[] distances, int[] predecessors) {
            this.source = source;
            this.distances = distances;
            this.predecessors = predecessors;
        }

        public int getSource() {
            return source;
        }

        public int[] getDistances() {
            return distances.clone();
        }

        public int[] getPredecessors() {
            return predecessors.clone();
        }

        public int getDistanceTo(int target) {
            validateTarget(target);
            return distances[target];
        }

        /**
         * Reconstructs the shortest path from {@code source} to {@code target}.
         *
         * @return list of vertex indices from source to target, or an empty list if unreachable
         */
        public List<Integer> getPathTo(int target) {
            validateTarget(target);
            if (distances[target] == Integer.MAX_VALUE) {
                return Collections.emptyList();
            }
            List<Integer> path = new ArrayList<>();
            for (int v = target; v != -1; v = predecessors[v]) {
                path.add(v);
            }
            Collections.reverse(path);
            return path;
        }

        private void validateTarget(int target) {
            if (target < 0 || target >= distances.length) {
                throw new IndexOutOfBoundsException("Target vertex " + target + " out of range");
            }
        }

        public void printShortestPaths() {
            System.out.println("Dijkstra shortest paths from vertex " + source + ":");
            for (int v = 0; v < distances.length; v++) {
                if (distances[v] == Integer.MAX_VALUE) {
                    System.out.println("  " + source + " -> " + v + ": unreachable");
                } else {
                    System.out.println("  " + source + " -> " + v
                            + ": dist=" + distances[v]
                            + ", path=" + getPathTo(v));
                }
            }
        }
    }

    /**
     * Computes shortest paths from {@code source} to all vertices in a non-negative weighted graph.
     *
     * @throws IllegalArgumentException if any edge has a negative weight
     */
    public static Result shortestPaths(Graph graph, int source) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null");
        }
        int n = graph.getVertices();
        if (source < 0 || source >= n) {
            throw new IndexOutOfBoundsException("Source vertex " + source + " out of range");
        }

        for (Edge edge : graph.getEdges()) {
            if (edge.getWeight() < 0) {
                throw new IllegalArgumentException(
                        "Dijkstra does not support negative edge weights: " + edge);
            }
        }

        int[] dist = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[source] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{source, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            int d = current[1];
            if (d > dist[u]) {
                continue; // skip stale priority queue entry
            }

            for (Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDestination();
                int w = edge.getWeight();
                if (dist[u] != Integer.MAX_VALUE && (long) dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    prev[v] = u;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        return new Result(source, dist, prev);
    }
}
