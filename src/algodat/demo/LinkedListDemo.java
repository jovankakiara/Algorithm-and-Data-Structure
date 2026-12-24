package algodat.demo;

import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.oop.FinanceDepartment;
import algodat.oop.RegularStudent;
import algodat.oop.ScholarshipStudent;
import algodat.oop.Student;
import algodat.oop.StudentList;
import algodat.oop.TransferStudent;

/**
 * Demonstrates all four {@link LinkedList} implementations, verifies circular and
 * doubly-linked invariants, and runs the preserved {@link StudentList} OOP billing demo.
 */
public class LinkedListDemo {

    private static void verify(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("LinkedListDemo check failed: " + message);
        }
    }

    private static <T> void assertCircularSinglyInvariant(CircularSinglyLinkedList<T> list) {
        if (list.isEmpty()) {
            verify(list.getHead() == null && list.getTail() == null, "empty CSLL head/tail must be null");
        } else {
            verify(list.getTail().getNext() == list.getHead(), "CSLL invariant tail.next == head violated");
        }
    }

    private static <T> void assertCircularDoublyInvariant(CircularDoublyLinkedList<T> list) {
        if (list.isEmpty()) {
            verify(list.getHead() == null && list.getTail() == null, "empty CDLL head/tail must be null");
        } else {
            DoubleNode<T> head = list.getHead();
            DoubleNode<T> tail = list.getTail();
            verify(tail.getNext() == head, "CDLL invariant tail.next == head violated");
            verify(head.getPrev() == tail, "CDLL invariant head.prev == tail violated");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. SinglyLinkedList ===");
        SinglyLinkedList<Integer> sll = new SinglyLinkedList<>(20);
        sll.append(30);
        sll.prepend(10);
        verify(sll.insert(1, 15), "SLL insert(1, 15)");
        verify(sll.set(2, 25), "SLL set(2, 25)");
        verify(sll.get(2) == 25, "SLL get(2) == 25");
        verify(sll.indexOf(25) == 2, "SLL indexOf(25) == 2");
        System.out.print("List: ");
        sll.printList();
        sll.reverse();
        System.out.print("Reversed: ");
        sll.printList();
        verify(sll.removeFirst() == 30 && sll.removeLast() == 10, "SLL removeFirst/removeLast");
        verify(sll.removeByValue(15), "SLL removeByValue(15)");
        System.out.print("After removals: ");
        sll.printList();

        System.out.println("\n=== 2. CircularSinglyLinkedList ===");
        CircularSinglyLinkedList<String> csll = new CircularSinglyLinkedList<>("B");
        assertCircularSinglyInvariant(csll);
        csll.prepend("A");
        assertCircularSinglyInvariant(csll);
        csll.append("D");
        assertCircularSinglyInvariant(csll);
        csll.insert(2, "C");
        assertCircularSinglyInvariant(csll);
        verify(csll.set(1, "B1"), "CSLL set(1, B1)");
        verify("C".equals(csll.get(2)), "CSLL get(2) == C");
        verify(csll.indexOf("D") == 3, "CSLL indexOf(D) == 3");
        System.out.print("List: ");
        csll.printList();
        verify("A".equals(csll.removeFirst()), "CSLL removeFirst");
        assertCircularSinglyInvariant(csll);
        verify("D".equals(csll.removeLast()), "CSLL removeLast");
        assertCircularSinglyInvariant(csll);
        System.out.print("After removeFirst/removeLast: ");
        csll.printList();
        System.out.println("Invariant tail.next == head: OK");

        System.out.println("\n=== 3. DoublyLinkedList ===");
        DoublyLinkedList<Integer> dll = new DoublyLinkedList<>(2);
        dll.prepend(1);
        dll.append(4);
        dll.insert(2, 3);
        dll.append(5);
        verify(dll.get(3) == 4 && dll.get(1) == 2, "DLL bidirectional get");
        verify(dll.set(4, 50), "DLL set(4, 50)");
        System.out.print("Forward : ");
        dll.printList();
        System.out.print("Reverse : ");
        dll.printReverse();
        verify(dll.remove(2) == 3, "DLL remove(2)");
        verify(dll.removeFirst() == 1 && dll.removeLast() == 50, "DLL removeFirst/removeLast");
        System.out.print("Remaining: ");
        dll.printList();

        System.out.println("\n=== 4. CircularDoublyLinkedList ===");
        CircularDoublyLinkedList<Integer> cdll = new CircularDoublyLinkedList<>(200);
        assertCircularDoublyInvariant(cdll);
        cdll.prepend(100);
        assertCircularDoublyInvariant(cdll);
        cdll.append(400);
        assertCircularDoublyInvariant(cdll);
        cdll.insert(2, 300);
        assertCircularDoublyInvariant(cdll);
        verify(cdll.get(3) == 400 && cdll.set(0, 110), "CDLL get/set");
        assertCircularDoublyInvariant(cdll);
        System.out.print("Forward : ");
        cdll.printList();
        System.out.print("Reverse : ");
        cdll.printReverse();
        verify(cdll.remove(1) == 200, "CDLL remove(1)");
        assertCircularDoublyInvariant(cdll);
        verify(cdll.removeFirst() == 110 && cdll.removeLast() == 400, "CDLL removeFirst/removeLast");
        assertCircularDoublyInvariant(cdll);
        System.out.print("Remaining: ");
        cdll.printList();
        System.out.println("Invariants tail.next == head & head.prev == tail: OK");

        System.out.println("\n=== 5. Preserved OOP StudentList & FinanceDepartment Demo ===");
        StudentList studentList = new StudentList();
        FinanceDepartment finance = new FinanceDepartment();

        studentList.append(new RegularStudent("F1D02561", "Andi Pratama", "Informatics", 3.45));
        studentList.append(new ScholarshipStudent("F1D02515", "Siti Rahma", "Information Systems", 3.90));
        studentList.prepend(new TransferStudent("F1D02509", "Budi Santoso", "Informatics", 3.10));
        studentList.insert(2, new RegularStudent("F1D02522", "Dewi Lestari", "Informatics", 3.60));
        System.out.println("Number of students = " + studentList.getLength());
        for (int i = 0; i < studentList.getLength(); i++) {
            System.out.println("  [" + i + "] " + studentList.get(i));
        }

        Student target = new ScholarshipStudent("F1D02515", "Siti Rahma", "Information Systems", 3.90);
        System.out.println("Search student ID " + target.getStudentId() + " -> index " + studentList.indexOf(target));
        Student idResult = studentList.findByStudentId("F1D02561");
        Student nameResult = studentList.findByName("Dewi Lestari");
        verify(idResult != null && nameResult != null, "StudentList lookups");
        finance.printBill(idResult);
        finance.printBill(nameResult);
        finance.printBill(target);

        System.out.println("Delete first: " + studentList.removeFirst());
        System.out.println("Delete last : " + studentList.removeLast());
        Student toDelete = new RegularStudent("F1D02522", "Dewi Lestari", "Informatics", 3.60);
        Student notFound = new RegularStudent("X9D999999999", "Not Found", "Informatics", 0.0);
        verify(studentList.removeByValue(toDelete), "Delete existing student");
        verify(!studentList.removeByValue(notFound), "Delete non-existing student");

        studentList.append(new ScholarshipStudent("F1D02545", "Nadia Putri", "Informatics", 3.80));
        studentList.append(new TransferStudent("F1D02552", "Fajar Nugroho", "Information Systems", 3.30));
        System.out.println("Delete index 1: " + studentList.remove(1));
        System.out.println("Final students (" + studentList.getLength() + "): " + studentList);
    }
}
