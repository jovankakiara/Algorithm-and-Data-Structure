package algodat.queue;

import java.util.NoSuchElementException;

/**
 * Sorted linked-list priority queue using {@link PriorityNode}.
 * Lower integer priority values are dequeued first. Elements with equal priority
 * preserve FIFO insertion order (stable).
 *
 * @param <T> the element type stored in the priority queue
 */
public class PriorityQueue<T> {
    private PriorityNode<T> head;
    private int size;

    public PriorityQueue() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Inserts a value with the given priority in O(n) time, maintaining FIFO order for ties.
     *
     * @param value    the element to enqueue
     * @param priority priority rank (smaller integer = higher priority)
     */
    public void enqueue(T value, int priority) {
        PriorityNode<T> newNode = new PriorityNode<>(value, priority);
        if (head == null || priority < head.getPriority()) {
            newNode.setNext(head);
            head = newNode;
        } else {
            PriorityNode<T> current = head;
            while (current.getNext() != null && current.getNext().getPriority() <= priority) {
                current = current.getNext();
            }
            newNode.setNext(current.getNext());
            current.setNext(newNode);
        }
        size++;
    }

    /** Removes and returns the highest-priority element in O(1) time. */
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("PriorityQueue is empty");
        }
        T removed = head.getValue();
        head = head.getNext();
        size--;
        return removed;
    }

    /** Returns the highest-priority element without removing it in O(1) time. */
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("PriorityQueue is empty");
        }
        return head.getValue();
    }

    /** Returns the priority value of the front element in O(1) time. */
    public int peekPriority() {
        if (isEmpty()) {
            throw new NoSuchElementException("PriorityQueue is empty");
        }
        return head.getPriority();
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public void printQueue() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "PriorityQueue: []";
        }
        StringBuilder sb = new StringBuilder("PriorityQueue: [");
        PriorityNode<T> current = head;
        while (current != null) {
            sb.append(current);
            current = current.getNext();
            if (current != null) {
                sb.append(" -> ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
