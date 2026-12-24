package algodat.linkedlist;

/**
 * Abstract base ADT for linked list implementations in Algodat.
 *
 * @param <T> the element type stored in the list
 */
public abstract class LinkedList<T> {
    protected Node<T> head;
    protected Node<T> tail;
    protected int length;

    /**
     * Creates an empty linked list.
     */
    protected LinkedList() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    public Node<T> getHead() {
        return head;
    }

    public void setHead(Node<T> head) {
        this.head = head;
    }

    public Node<T> getTail() {
        return tail;
    }

    public void setTail(Node<T> tail) {
        this.tail = tail;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    /**
     * Indicates whether this list maintains circular links ({@code tail.next == head}).
     *
     * @return {@code true} if circular, {@code false} otherwise
     */
    public boolean isCircular() {
        return false;
    }

    /**
     * Indicates whether this list uses {@link DoubleNode} instances with {@code prev} pointers.
     *
     * @return {@code true} if doubly linked, {@code false} otherwise
     */
    public boolean isDoublyLinked() {
        return false;
    }

    /**
     * Removes all elements from the list.
     */
    public void clear() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    /**
     * Removes the first occurrence of the specified value if present.
     *
     * @param value the value to remove
     * @return {@code true} if an element was removed, {@code false} otherwise
     */
    public boolean removeByValue(T value) {
        int index = indexOf(value);
        if (index == -1) {
            return false;
        }
        remove(index);
        return true;
    }

    /** Appends a value to the end of the list. */
    public abstract void append(T value);

    /** Prepends a value to the start of the list. */
    public abstract void prepend(T value);

    /** Removes and returns the first element, throwing if empty. */
    public abstract T removeFirst();

    /** Removes and returns the last element, throwing if empty. */
    public abstract T removeLast();

    /** Returns the element at {@code index}, throwing if out of bounds. */
    public abstract T get(int index);

    /** Updates the element at {@code index}; returns {@code false} if out of bounds. */
    public abstract boolean set(int index, T value);

    /** Inserts {@code value} at {@code index}; returns {@code false} if out of bounds. */
    public abstract boolean insert(int index, T value);

    /** Removes and returns the element at {@code index}, throwing if out of bounds. */
    public abstract T remove(int index);

    /** Returns the zero-based index of the first matching value, or {@code -1}. */
    public abstract int indexOf(T value);

    /** Prints the list contents from head to tail. */
    public abstract void printList();
}
