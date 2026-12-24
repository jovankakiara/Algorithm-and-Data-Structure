package algodat.queue;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Fixed-capacity circular ring-buffer {@link Queue} implementation.
 * All operations run in O(1) time and O(capacity) space.
 *
 * @param <T> the element type stored in the queue
 */
public class CircularArrayQueue<T> implements Queue<T> {
    private static final int DEFAULT_CAPACITY = 16;

    private final Object[] buffer;
    private final int capacity;
    private int front;
    private int rear;
    private int count;

    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    public CircularArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive, got: " + capacity);
        }
        this.capacity = capacity;
        this.buffer = new Object[capacity];
        this.front = 0;
        this.rear = 0;
        this.count = 0;
    }

    public boolean isFull() {
        return count == capacity;
    }

    public int capacity() {
        return capacity;
    }

    @Override
    public void enqueue(T value) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full (capacity=" + capacity + ")");
        }
        buffer[rear] = value;
        rear = (rear + 1) % capacity;
        count++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        T value = elementAt(front);
        buffer[front] = null;
        front = (front + 1) % capacity;
        count--;
        return value;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return elementAt(front);
    }

    @SuppressWarnings("unchecked")
    private T elementAt(int index) {
        return (T) buffer[index];
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public void clear() {
        Arrays.fill(buffer, null);
        front = 0;
        rear = 0;
        count = 0;
    }

    public void printQueue() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "CircularArrayQueue(front -> rear): []";
        }
        StringBuilder sb = new StringBuilder("CircularArrayQueue(front -> rear): [");
        for (int i = 0; i < count; i++) {
            sb.append(buffer[(front + i) % capacity]);
            if (i < count - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
