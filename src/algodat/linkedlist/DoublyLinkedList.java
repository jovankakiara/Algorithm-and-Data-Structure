package algodat.linkedlist;

import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Doubly linked list using {@link DoubleNode} with O(1) head/tail operations
 * and O(n/2) bidirectional indexed access.
 *
 * @param <T> the element type stored in the list
 */
public class DoublyLinkedList<T> extends LinkedList<T> {

    public DoublyLinkedList() {
        super();
    }

    public DoublyLinkedList(T value) {
        super();
        DoubleNode<T> node = new DoubleNode<>(value);
        this.head = node;
        this.tail = node;
        this.length = 1;
    }

    @Override
    public boolean isDoublyLinked() {
        return true;
    }

    @Override
    public DoubleNode<T> getHead() {
        return (DoubleNode<T>) super.getHead();
    }

    @Override
    public DoubleNode<T> getTail() {
        return (DoubleNode<T>) super.getTail();
    }

    @Override
    public void append(T value) {
        DoubleNode<T> newNode = new DoubleNode<>(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            DoubleNode<T> oldTail = getTail();
            oldTail.setNext(newNode);
            newNode.setPrev(oldTail);
            tail = newNode;
        }
        length++;
    }

    @Override
    public void prepend(T value) {
        DoubleNode<T> newNode = new DoubleNode<>(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            DoubleNode<T> oldHead = getHead();
            newNode.setNext(oldHead);
            oldHead.setPrev(newNode);
            head = newNode;
        }
        length++;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        DoubleNode<T> oldHead = getHead();
        T removed = oldHead.getValue();
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            DoubleNode<T> newHead = oldHead.getNext();
            newHead.setPrev(null);
            oldHead.setNext(null);
            head = newHead;
        }
        length--;
        return removed;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        DoubleNode<T> oldTail = getTail();
        T removed = oldTail.getValue();
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            DoubleNode<T> newTail = oldTail.getPrev();
            newTail.setNext(null);
            oldTail.setPrev(null);
            tail = newTail;
        }
        length--;
        return removed;
    }

    /**
     * Retrieves the node at {@code index} using O(n/2) bidirectional traversal.
     */
    protected DoubleNode<T> getNode(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for length " + length);
        }
        DoubleNode<T> current;
        if (index < length / 2) {
            current = getHead();
            for (int i = 0; i < index; i++) {
                current = current.getNext();
            }
        } else {
            current = getTail();
            for (int i = length - 1; i > index; i--) {
                current = current.getPrev();
            }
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
        DoubleNode<T> after = getNode(index);
        DoubleNode<T> before = after.getPrev();
        DoubleNode<T> newNode = new DoubleNode<>(value);
        newNode.setPrev(before);
        newNode.setNext(after);
        before.setNext(newNode);
        after.setPrev(newNode);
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
        DoubleNode<T> target = getNode(index);
        DoubleNode<T> before = target.getPrev();
        DoubleNode<T> after = target.getNext();
        before.setNext(after);
        after.setPrev(before);
        target.setPrev(null);
        target.setNext(null);
        length--;
        return target.getValue();
    }

    @Override
    public int indexOf(T value) {
        DoubleNode<T> current = getHead();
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

    @Override
    public void printList() {
        System.out.println(this);
    }

    /**
     * Prints the list contents from tail to head.
     */
    public void printReverse() {
        if (isEmpty()) {
            System.out.println("[]");
            return;
        }
        StringBuilder sb = new StringBuilder("[");
        DoubleNode<T> current = getTail();
        while (current != null) {
            sb.append(current.getValue());
            current = current.getPrev();
            if (current != null) {
                sb.append(" <-> ");
            }
        }
        sb.append("]");
        System.out.println(sb);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        DoubleNode<T> current = getHead();
        while (current != null) {
            sb.append(current.getValue());
            current = current.getNext();
            if (current != null) {
                sb.append(" <-> ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
