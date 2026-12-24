package algodat.linkedlist;

import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Circular doubly linked list maintaining both {@code tail.next == head} and
 * {@code head.prev == tail} in all non-empty states.
 * Provides O(1) head/tail operations and O(n/2) bidirectional indexed access.
 *
 * @param <T> the element type stored in the list
 */
public class CircularDoublyLinkedList<T> extends LinkedList<T> {

    public CircularDoublyLinkedList() {
        super();
    }

    public CircularDoublyLinkedList(T value) {
        super();
        DoubleNode<T> node = new DoubleNode<>(value);
        node.setNext(node);
        node.setPrev(node);
        this.head = node;
        this.tail = node;
        this.length = 1;
    }

    @Override
    public boolean isCircular() {
        return true;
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
            newNode.setNext(newNode);
            newNode.setPrev(newNode);
            head = newNode;
            tail = newNode;
        } else {
            DoubleNode<T> oldHead = getHead();
            DoubleNode<T> oldTail = getTail();
            newNode.setPrev(oldTail);
            newNode.setNext(oldHead);
            oldTail.setNext(newNode);
            oldHead.setPrev(newNode);
            tail = newNode;
        }
        length++;
    }

    @Override
    public void prepend(T value) {
        DoubleNode<T> newNode = new DoubleNode<>(value);
        if (isEmpty()) {
            newNode.setNext(newNode);
            newNode.setPrev(newNode);
            head = newNode;
            tail = newNode;
        } else {
            DoubleNode<T> oldHead = getHead();
            DoubleNode<T> oldTail = getTail();
            newNode.setNext(oldHead);
            newNode.setPrev(oldTail);
            oldHead.setPrev(newNode);
            oldTail.setNext(newNode);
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
            DoubleNode<T> curTail = getTail();
            newHead.setPrev(curTail);
            curTail.setNext(newHead);
            oldHead.setNext(null);
            oldHead.setPrev(null);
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
            DoubleNode<T> curHead = getHead();
            newTail.setNext(curHead);
            curHead.setPrev(newTail);
            oldTail.setNext(null);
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
        if (isEmpty()) {
            return -1;
        }
        DoubleNode<T> current = getHead();
        int index = 0;
        do {
            if (Objects.equals(current.getValue(), value)) {
                return index;
            }
            current = current.getNext();
            index++;
        } while (current != getHead());
        return -1;
    }

    @Override
    public void printList() {
        System.out.println(this);
    }

    /**
     * Prints the circular list contents backward from tail to head using {@code do-while}.
     */
    public void printReverse() {
        if (isEmpty()) {
            System.out.println("[]");
            return;
        }
        StringBuilder sb = new StringBuilder("[");
        DoubleNode<T> current = getTail();
        do {
            sb.append(current.getValue());
            current = current.getPrev();
            if (current != getTail()) {
                sb.append(" <-> ");
            }
        } while (current != getTail());
        sb.append(" <-> (tail)]");
        System.out.println(sb);
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        DoubleNode<T> current = getHead();
        do {
            sb.append(current.getValue());
            current = current.getNext();
            if (current != getHead()) {
                sb.append(" <-> ");
            }
        } while (current != getHead());
        sb.append(" <-> (head)]");
        return sb.toString();
    }
}
