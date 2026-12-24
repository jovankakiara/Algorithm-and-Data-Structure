package algodat.linkedlist;

import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Circular singly linked list maintaining {@code tail.next == head} for all non-empty states.
 * Uses {@code do-while} traversal across all read and search operations.
 *
 * @param <T> the element type stored in the list
 */
public class CircularSinglyLinkedList<T> extends LinkedList<T> {

    public CircularSinglyLinkedList() {
        super();
    }

    public CircularSinglyLinkedList(T value) {
        super();
        Node<T> node = new Node<>(value);
        this.head = node;
        this.tail = node;
        this.tail.setNext(this.head);
        this.length = 1;
    }

    @Override
    public boolean isCircular() {
        return true;
    }

    @Override
    public void append(T value) {
        Node<T> newNode = new Node<>(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            tail.setNext(head);
        } else {
            newNode.setNext(head);
            tail.setNext(newNode);
            tail = newNode;
        }
        length++;
    }

    @Override
    public void prepend(T value) {
        Node<T> newNode = new Node<>(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            tail.setNext(head);
        } else {
            newNode.setNext(head);
            head = newNode;
            tail.setNext(head);
        }
        length++;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        T removed = head.getValue();
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            head = head.getNext();
            tail.setNext(head);
        }
        length--;
        return removed;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        T removed = tail.getValue();
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            Node<T> prev = head;
            while (prev.getNext() != tail) {
                prev = prev.getNext();
            }
            prev.setNext(head);
            tail = prev;
        }
        length--;
        return removed;
    }

    protected Node<T> getNode(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for length " + length);
        }
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current;
    }

    @Override
    public T get(int index) {
        return getNode(index).getValue();
    }

    @Override
    public boolean set(int index, T value) {
        if (index < 0 || index >= length) {
            return false;
        }
        getNode(index).setValue(value);
        return true;
    }

    @Override
    public boolean insert(int index, T value) {
        if (index < 0 || index > length) {
            return false;
        }
        if (index == 0) {
            prepend(value);
            return true;
        }
        if (index == length) {
            append(value);
            return true;
        }
        Node<T> prev = getNode(index - 1);
        Node<T> newNode = new Node<>(value);
        newNode.setNext(prev.getNext());
        prev.setNext(newNode);
        length++;
        return true;
    }

    @Override
    public T remove(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for length " + length);
        }
        if (index == 0) {
            return removeFirst();
        }
        if (index == length - 1) {
            return removeLast();
        }
        Node<T> prev = getNode(index - 1);
        Node<T> target = prev.getNext();
        prev.setNext(target.getNext());
        length--;
        return target.getValue();
    }

    @Override
    public int indexOf(T value) {
        if (isEmpty()) {
            return -1;
        }
        Node<T> current = head;
        int index = 0;
        do {
            if (Objects.equals(current.getValue(), value)) {
                return index;
            }
            current = current.getNext();
            index++;
        } while (current != head);
        return -1;
    }

    @Override
    public void printList() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        do {
            sb.append(current.getValue());
            current = current.getNext();
            if (current != head) {
                sb.append(" -> ");
            }
        } while (current != head);
        sb.append(" -> (head)]");
        return sb.toString();
    }
}
