package algodat.linkedlist;

/**
 * Doubly linked node extending {@link Node} with a {@code prev} pointer.
 *
 * @param <T> the type of value stored in this node
 */
public class DoubleNode<T> extends Node<T> {
    protected DoubleNode<T> prev;

    /**
     * Creates a doubly linked node with the given value and {@code null} links.
     *
     * @param value the value to store
     */
    public DoubleNode(T value) {
        super(value);
        this.prev = null;
    }

    /**
     * Returns the previous node in the list, or {@code null} if none.
     *
     * @return the previous node
     */
    public DoubleNode<T> getPrev() {
        return prev;
    }

    /**
     * Sets the previous node reference.
     *
     * @param prev the node that should precede this node
     */
    public void setPrev(DoubleNode<T> prev) {
        this.prev = prev;
    }

    @Override
    public DoubleNode<T> getNext() {
        return (DoubleNode<T>) super.getNext();
    }

    @Override
    public void setNext(Node<T> next) {
        if (next != null && !(next instanceof DoubleNode<?>)) {
            throw new IllegalArgumentException("DoubleNode.next must be a DoubleNode or null");
        }
        super.setNext(next);
    }
}
