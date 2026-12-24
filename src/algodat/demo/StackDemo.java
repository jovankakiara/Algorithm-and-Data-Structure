package algodat.demo;

import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;

/**
 * Demonstrates {@link LinkedStack} and {@link InfixToPostfix} expression conversion/evaluation
 * (replacing the interactive duplicate {@code Main (1).java} with deterministic verification).
 */
public class StackDemo {

    private static void verify(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("StackDemo check failed: " + message);
        }
    }

    private static void expectError(String label, Runnable action) {
        try {
            action.run();
            throw new AssertionError("Expected IllegalArgumentException for: " + label);
        } catch (IllegalArgumentException ex) {
            System.out.println("  [OK] " + label + " -> " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. LinkedStack (LIFO) ===");
        LinkedStack<String> stack = new LinkedStack<>();
        stack.push("bottom");
        stack.push("middle");
        stack.push("top");
        stack.printStack();
        verify("top".equals(stack.peek()) && stack.size() == 3, "peek/size");
        verify("top".equals(stack.pop()), "pop top");
        verify("middle".equals(stack.pop()), "pop middle");
        verify("bottom".equals(stack.pop()) && stack.isEmpty(), "pop bottom/isEmpty");
        System.out.println("Stack empty after pops: OK");

        System.out.println("\n=== 2. InfixToPostfix Conversion & Evaluation ===");
        String[] numericExpressions = {
                "3 + 4 * 2 / (1 - 5) ^ 2 ^ 3",
                "12.5 + 3.5 * 2",
                "(-5 + 11) * (2.5 + 1.5)",
                "2 ^ 3 ^ 2",
                "-4 * -2.5"
        };
        double[] expectedResults = {
                3.0 + (4.0 * 2.0) / Math.pow(1.0 - 5.0, Math.pow(2.0, 3.0)),
                19.5,
                24.0,
                512.0,
                10.0
        };

        for (int i = 0; i < numericExpressions.length; i++) {
            String expr = numericExpressions[i];
            String postfix = InfixToPostfix.toPostfix(expr);
            double value = InfixToPostfix.evaluatePostfix(postfix);
            verify(Math.abs(value - expectedResults[i]) < 1e-9,
                    "Mismatch for '" + expr + "': got " + value + ", expected " + expectedResults[i]);
            System.out.printf("  Infix: %-28s | Postfix: %-28s | Result: %.6f%n", expr, postfix, value);
        }

        String symbolic = "A + B * (C ^ D - E)";
        String symPostfix = InfixToPostfix.toPostfix(symbolic);
        verify("A B C D ^ E - * +".equals(symPostfix), "Symbolic postfix mismatch: " + symPostfix);
        System.out.println("  Symbolic Infix: " + symbolic + " -> Postfix: " + symPostfix);

        System.out.println("\n=== 3. Error Handling Guards ===");
        expectError("divide by zero", () -> InfixToPostfix.evaluateInfix("10 / (5 - 5)"));
        expectError("unbalanced ')'", () -> InfixToPostfix.toPostfix("3 + 4)"));
        expectError("unbalanced '('", () -> InfixToPostfix.toPostfix("(3 + 4"));
        expectError("invalid number", () -> InfixToPostfix.toPostfix("1.2.3 + 4"));
        expectError("invalid character", () -> InfixToPostfix.toPostfix("2 @ 3"));
    }
}
