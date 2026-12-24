package algodat.queue;

/**
 * Queue ADT interface following First-In, First-Out (FIFO) semantics.
 *
 * @param <T> the element type stored in the queue
 */
public interface Queue<T> {

    /** Adds an element to the rear of the queue. */
    void enqueue(T value);

    /** Removes and returns the front element, throwing if empty. */
    T dequeue();

    /** Returns the front element without removing it, throwing if empty. */
    T peek();

    /** Returns {@code true} if the queue contains no elements. */
    boolean isEmpty();

    /** Returns the number of elements currently in the queue. */
    int size();

    /** Removes all elements from the queue. */
    void clear();
}
