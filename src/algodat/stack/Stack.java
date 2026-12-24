package algodat.stack;

/**
 * Stack ADT interface following Last-In, First-Out (LIFO) semantics.
 *
 * @param <T> the element type stored in the stack
 */
public interface Stack<T> {

    /** Pushes an element onto the top of the stack. */
    void push(T value);

    /** Removes and returns the top element, throwing if empty. */
    T pop();

    /** Returns the top element without removing it, throwing if empty. */
    T peek();

    /** Returns {@code true} if the stack contains no elements. */
    boolean isEmpty();

    /** Returns the number of elements currently in the stack. */
    int size();

    /** Removes all elements from the stack. */
    void clear();
}
