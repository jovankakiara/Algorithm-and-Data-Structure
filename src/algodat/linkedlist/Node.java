package algodat.linkedlist;

/**
 * Singly linked node storing a generic value and a reference to the next node.
 *
 * @param <T> the type of value stored in this node
 */
public class Node<T> {
    protected T value;
    protected Node<T> next;

    /**
     * Creates a node with the given value and a {@code null} next reference.
     *
     * @param value the value to store
     */
    public Node(T value) {
        this.value = value;
        this.next = null;
    }

    /**
     * Returns the value stored in this node.
     *
     * @return the stored value
     */
    public T getValue() {
        return value;
    }

    /**
     * Updates the value stored in this node.
     *
     * @param value the new value
     */
    public void setValue(T value) {
        this.value = value;
    }

    /**
     * Returns the next node in the list, or {@code null} if none.
     *
     * @return the next node
     */
    public Node<T> getNext() {
        return next;
    }

    /**
     * Sets the next node reference.
     *
     * @param next the node that should follow this node
     */
    public void setNext(Node<T> next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
