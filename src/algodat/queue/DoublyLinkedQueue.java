package algodat.queue;

import algodat.linkedlist.DoublyLinkedList;
import java.util.NoSuchElementException;

/**
 * Queue / Deque implementation backed by {@link DoublyLinkedList}.
 * Provides O(1) FIFO queue operations plus O(1) front/rear deque operations.
 *
 * @param <T> the element type stored in the queue
 */
public class DoublyLinkedQueue<T> implements Queue<T> {
    private final DoublyLinkedList<T> list;

    public DoublyLinkedQueue() {
        this.list = new DoublyLinkedList<>();
    }

    @Override
    public void enqueue(T value) {
        list.append(value);
    }

    /** Inserts an element at the front of the queue in O(1) time. */
    public void enqueueFront(T value) {
        list.prepend(value);
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.removeFirst();
    }

    /** Removes and returns the rear element in O(1) time. */
    public T dequeueRear() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.removeLast();
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.getHead().getValue();
    }

    /** Returns the rear element without removing it in O(1) time. */
    public T peekRear() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.getTail().getValue();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public int size() {
        return list.getLength();
    }

    @Override
    public void clear() {
        list.clear();
    }

    public void printQueue() {
        System.out.println(this);
    }

    public void printReverse() {
        System.out.print("Queue(rear -> front): ");
        list.printReverse();
    }

    @Override
    public String toString() {
        return "Queue(front -> rear): " + list;
    }
}
