package algodat.demo;

/**
 * Runs all Algodat module demonstrations sequentially.
 */
public class AllDemos {

    public static void main(String[] args) {
        String banner = "============================================================";

        System.out.println(banner);
        System.out.println("                ALGODAT FULL DEMO SUITE");
        System.out.println(banner);

        System.out.println("\n" + banner + "\nMODULE 1: LINKED LISTS & OOP\n" + banner);
        LinkedListDemo.main(args);

        System.out.println("\n" + banner + "\nMODULE 2: SORTING ALGORITHMS\n" + banner);
        SortingDemo.main(args);

        System.out.println("\n" + banner + "\nMODULE 3: STACK & INFIX-TO-POSTFIX\n" + banner);
        StackDemo.main(args);

        System.out.println("\n" + banner + "\nMODULE 4: QUEUES & PALINDROME CHECKER\n" + banner);
        QueueDemo.main(args);

        System.out.println("\n" + banner + "\nMODULE 5: TREES & HEAP\n" + banner);
        TreeDemo.main(args);

        System.out.println("\n" + banner + "\nMODULE 6: GRAPHS\n" + banner);
        GraphDemo.main(args);

        System.out.println("\n" + banner);
        System.out.println("       ALL ALGODAT DEMOS COMPLETED SUCCESSFULLY");
        System.out.println(banner);
    }
}
