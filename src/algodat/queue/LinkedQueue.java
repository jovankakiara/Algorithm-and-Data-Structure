package algodat.queue;

import algodat.linkedlist.SinglyLinkedList;
import java.util.NoSuchElementException;

/**
 * FIFO {@link Queue} implementation backed by {@link SinglyLinkedList}.
 * All operations run in O(1) time.
 *
 * @param <T> the element type stored in the queue
 */
public class LinkedQueue<T> implements Queue<T> {
    private final SinglyLinkedList<T> list;

    public LinkedQueue() {
        this.list = new SinglyLinkedList<>();
    }

    @Override
    public void enqueue(T value) {
        list.append(value);
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.removeFirst();
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return list.getHead().getValue();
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

    @Override
    public String toString() {
        return "Queue(front -> rear): " + list;
    }
}
