package algodat.demo;

import algodat.queue.CircularArrayQueue;
import algodat.queue.DoublyLinkedQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PriorityQueue;
import algodat.stack.LinkedStack;

/**
 * Demonstrates {@link LinkedQueue}, {@link DoublyLinkedQueue}, {@link CircularArrayQueue},
 * {@link PriorityQueue}, and a palindrome checker combining {@link LinkedStack} and {@link LinkedQueue}.
 */
public class QueueDemo {

    private static void verify(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("QueueDemo check failed: " + message);
        }
    }

    public static boolean isPalindrome(String text) {
        LinkedStack<Character> stack = new LinkedStack<>();
        LinkedQueue<Character> queue = new LinkedQueue<>();

        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));
            if (Character.isLetterOrDigit(c)) {
                stack.push(c);
                queue.enqueue(c);
            }
        }

        while (!stack.isEmpty()) {
            if (!stack.pop().equals(queue.dequeue())) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("=== 1. LinkedQueue (FIFO) ===");
        LinkedQueue<String> lq = new LinkedQueue<>();
        lq.enqueue("Job-1");
        lq.enqueue("Job-2");
        lq.enqueue("Job-3");
        lq.printQueue();
        verify("Job-1".equals(lq.peek()), "LQ peek");
        verify("Job-1".equals(lq.dequeue()) && "Job-2".equals(lq.dequeue()), "LQ FIFO dequeue");
        System.out.println("Remaining: " + lq);

        System.out.println("\n=== 2. DoublyLinkedQueue (Queue / Deque) ===");
        DoublyLinkedQueue<Integer> dlq = new DoublyLinkedQueue<>();
        dlq.enqueue(20);
        dlq.enqueueFront(10);
        dlq.enqueue(30);
        dlq.enqueue(40);
        dlq.printQueue();
        dlq.printReverse();
        verify(dlq.peek() == 10 && dlq.peekRear() == 40, "DLQ peek/peekRear");
        verify(dlq.dequeue() == 10 && dlq.dequeueRear() == 40, "DLQ dequeue/dequeueRear");
        System.out.println("After front/rear removals: " + dlq);

        System.out.println("\n=== 3. CircularArrayQueue (Ring Buffer Wrap-Around) ===");
        CircularArrayQueue<Integer> cq = new CircularArrayQueue<>(4);
        cq.enqueue(1);
        cq.enqueue(2);
        cq.enqueue(3);
        cq.enqueue(4);
        verify(cq.isFull(), "CQ should be full");
        try {
            cq.enqueue(5);
            throw new AssertionError("Expected IllegalStateException on full CircularArrayQueue");
        } catch (IllegalStateException ex) {
            System.out.println("  [OK] Full guard -> " + ex.getMessage());
        }
        verify(cq.dequeue() == 1 && cq.dequeue() == 2, "CQ dequeue before wrap");
        cq.enqueue(5);
        cq.enqueue(6);
        verify(cq.isFull() && cq.peek() == 3, "CQ wrap-around state");
        cq.printQueue();
        verify(cq.dequeue() == 3 && cq.dequeue() == 4
                && cq.dequeue() == 5 && cq.dequeue() == 6 && cq.isEmpty(), "CQ wrap-around order");

        System.out.println("\n=== 4. PriorityQueue (Stable Min-Priority) ===");
        PriorityQueue<String> pq = new PriorityQueue<>();
        pq.enqueue("Email", 3);
        pq.enqueue("CriticalAlert", 1);
        pq.enqueue("Backup", 2);
        pq.enqueue("Hotfix", 1);
        pq.enqueue("Report", 2);
        pq.printQueue();
        verify("CriticalAlert".equals(pq.dequeue()), "PQ 1st (p=1 FIFO)");
        verify("Hotfix".equals(pq.dequeue()), "PQ 2nd (p=1 FIFO)");
        verify("Backup".equals(pq.dequeue()), "PQ 3rd (p=2 FIFO)");
        verify("Report".equals(pq.dequeue()), "PQ 4th (p=2 FIFO)");
        verify("Email".equals(pq.dequeue()) && pq.isEmpty(), "PQ 5th (p=3)");
        System.out.println("Priority ordering & equal-priority FIFO stability: OK");

        System.out.println("\n=== 5. Palindrome Checker (LinkedStack + LinkedQueue) ===");
        String[] candidates = {
                "RaceCar",
                "A man, a plan, a canal: Panama",
                "Algodat",
                "No 'x' in Nixon",
                "12321"
        };
        boolean[] expected = {true, true, false, true, true};
        for (int i = 0; i < candidates.length; i++) {
            boolean result = isPalindrome(candidates[i]);
            verify(result == expected[i], "Palindrome mismatch for: " + candidates[i]);
            System.out.printf("  \"%s\" -> %s%n", candidates[i], result ? "PALINDROME" : "NOT palindrome");
        }
    }
}
