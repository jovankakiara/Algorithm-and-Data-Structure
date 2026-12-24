package algodat.queue;

/**
 * Node used by {@link PriorityQueue}, holding a value, an integer priority
 * (lower value indicates higher priority), and a link to the next node.
 *
 * @param <T> the element type stored in this node
 */
public class PriorityNode<T> {
    private T value;
    private int priority;
    private PriorityNode<T> next;

    public PriorityNode(T value, int priority) {
        this.value = value;
        this.priority = priority;
        this.next = null;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public PriorityNode<T> getNext() {
        return next;
    }

    public void setNext(PriorityNode<T> next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return value + "(p=" + priority + ")";
    }
}
