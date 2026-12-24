package algodat.linkedlist;

import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Singly linked list with head and tail pointers.
 *
 * @param <T> the element type stored in the list
 */
public class SinglyLinkedList<T> extends LinkedList<T> {

    public SinglyLinkedList() {
        super();
    }

    public SinglyLinkedList(T value) {
        super();
        Node<T> node = new Node<>(value);
        this.head = node;
        this.tail = node;
        this.length = 1;
    }

    @Override
    public void append(T value) {
        Node<T> newNode = new Node<>(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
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
        } else {
            newNode.setNext(head);
            head = newNode;
        }
        length++;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        T removed = head.getValue();
        head = head.getNext();
        length--;
        if (length == 0) {
            tail = null;
        }
        return removed;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        if (length == 1) {
            T removed = head.getValue();
            head = null;
            tail = null;
            length = 0;
            return removed;
        }
        Node<T> prev = head;
        while (prev.getNext() != tail) {
            prev = prev.getNext();
        }
        T removed = tail.getValue();
        prev.setNext(null);
        tail = prev;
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
        Node<T> current = head;
        int index = 0;
        while (current != null) {
            if (Objects.equals(current.getValue(), value)) {
                return index;
            }
            current = current.getNext();
            index++;
        }
        return -1;
    }

    /**
     * Reverses the list in place in O(n) time and O(1) extra space.
     */
    public void reverse() {
        if (length <= 1) {
            return;
        }
        Node<T> prev = null;
        Node<T> current = head;
        tail = head;
        while (current != null) {
            Node<T> next = current.getNext();
            current.setNext(prev);
            prev = current;
            current = next;
        }
        head = prev;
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
        while (current != null) {
            sb.append(current.getValue());
            current = current.getNext();
            if (current != null) {
                sb.append(" -> ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
