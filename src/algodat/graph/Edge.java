package algodat.graph;

import java.util.Objects;

/**
 * Immutable graph edge supporting weighted and unweighted graphs.
 * Natural ordering compares by {@code weight}, then {@code source}, then {@code destination}.
 */
public class Edge implements Comparable<Edge> {
    private final int source;
    private final int destination;
    private final int weight;

    public Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public Edge(int source, int destination) {
        this(source, destination, 1);
    }

    public int getSource() {
        return source;
    }

    public int getDestination() {
        return destination;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public int compareTo(Edge other) {
        int cmp = Integer.compare(this.weight, other.weight);
        if (cmp != 0) {
            return cmp;
        }
        cmp = Integer.compare(this.source, other.source);
        if (cmp != 0) {
            return cmp;
        }
        return Integer.compare(this.destination, other.destination);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Edge other)) {
            return false;
        }
        return source == other.source
                && destination == other.destination
                && weight == other.weight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, destination, weight);
    }

    @Override
    public String toString() {
        return "(" + source + " -> " + destination + ", w=" + weight + ")";
    }
}
