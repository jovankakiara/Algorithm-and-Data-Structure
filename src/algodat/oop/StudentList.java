package algodat.oop;

import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;

/**
 * Specialized {@link SinglyLinkedList} for {@link Student} records with ID and name lookups.
 * Preserved from the original repository and refactored onto generic {@code SinglyLinkedList<Student>}.
 */
public class StudentList extends SinglyLinkedList<Student> {

    public Student findByStudentId(String studentId) {
        Node<Student> current = getHead();
        while (current != null) {
            if (current.getValue().getStudentId().equals(studentId)) {
                return current.getValue();
            }
            current = current.getNext();
        }
        return null;
    }

    public Student findByName(String name) {
        Node<Student> current = getHead();
        while (current != null) {
            if (current.getValue().getName().equalsIgnoreCase(name)) {
                return current.getValue();
            }
            current = current.getNext();
        }
        return null;
    }
}
