package algodat.stack;

import algodat.linkedlist.SinglyLinkedList;
import java.util.NoSuchElementException;

/**
 * Linked-list-backed {@link Stack} implementation composing {@link SinglyLinkedList}.
 * All operations run in O(1) time.
 *
 * @param <T> the element type stored in the stack
 */
public class LinkedStack<T> implements Stack<T> {
    private final SinglyLinkedList<T> list;

    public LinkedStack() {
        this.list = new SinglyLinkedList<>();
    }

    @Override
    public void push(T value) {
        list.prepend(value);
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return list.removeFirst();
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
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

    public void printStack() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Stack(top -> bottom): " + list;
    }
}
