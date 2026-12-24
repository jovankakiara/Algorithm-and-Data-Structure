package algodat.stack;

/**
 * Infix-to-postfix converter and postfix/infix expression evaluator built on {@link LinkedStack}.
 * Upgraded from the original {@code Expression} class to use generic {@link LinkedStack} instead
 * of separate primitive stacks, and to signal errors via {@link IllegalArgumentException}.
 *
 * <p>Supports multi-digit integers, decimal numbers, unary negative numbers, alphabetic variable
 * identifiers, parentheses {@code ( )}, and binary operators {@code + - * / ^} (with
 * right-associative {@code ^}).
 */
public final class InfixToPostfix {

    private InfixToPostfix() {
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private static int precedence(char c) {
        return switch (c) {
            case '^' -> 3;
            case '*', '/' -> 2;
            case '+', '-' -> 1;
            default -> 0;
        };
    }

    /**
     * Converts an infix expression into a space-separated postfix expression.
     *
     * @param infix the infix expression string
     * @return trimmed space-separated postfix string
     * @throws IllegalArgumentException if the expression is null, blank, or malformed
     */
    public static String toPostfix(String infix) {
        if (infix == null || infix.isBlank()) {
            throw new IllegalArgumentException("Input expression cannot be null or empty");
        }

        LinkedStack<Character> operators = new LinkedStack<>();
        StringBuilder output = new StringBuilder();
        boolean expectOperand = true;

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (Character.isWhitespace(c)) {
                continue;
            }

            boolean isNegativeNumber = false;
            if (c == '-' && expectOperand && i + 1 < infix.length()) {
                char next = infix.charAt(i + 1);
                if (Character.isDigit(next) || next == '.') {
                    isNegativeNumber = true;
                }
            }

            if (Character.isDigit(c) || c == '.' || isNegativeNumber) {
                int dots = 0;
                int digits = 0;
                if (isNegativeNumber) {
                    output.append('-');
                    i++;
                }
                while (i < infix.length()
                        && (Character.isDigit(infix.charAt(i)) || infix.charAt(i) == '.')) {
                    char ch = infix.charAt(i);
                    if (ch == '.') {
                        dots++;
                    } else {
                        digits++;
                    }
                    output.append(ch);
                    i++;
                }
                if (dots > 1 || digits == 0) {
                    throw new IllegalArgumentException("Invalid number token in expression: " + infix);
                }
                output.append(' ');
                i--;
                expectOperand = false;
            } else if (Character.isLetter(c)) {
                while (i < infix.length() && Character.isLetterOrDigit(infix.charAt(i))) {
                    output.append(infix.charAt(i));
                    i++;
                }
                output.append(' ');
                i--;
                expectOperand = false;
            } else if (c == '(') {
                operators.push(c);
                expectOperand = true;
            } else if (c == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    output.append(operators.pop()).append(' ');
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Unbalanced parentheses in expression: " + infix);
                }
                operators.pop();
                expectOperand = false;
            } else if (isOperator(c)) {
                while (!operators.isEmpty() && isOperator(operators.peek())) {
                    char top = operators.peek();
                    if (precedence(top) > precedence(c)
                            || (precedence(top) == precedence(c) && c != '^')) {
                        output.append(operators.pop()).append(' ');
                    } else {
                        break;
                    }
                }
                operators.push(c);
                expectOperand = true;
            } else {
                throw new IllegalArgumentException("Invalid character '" + c + "' in expression: " + infix);
            }
        }

        while (!operators.isEmpty()) {
            char op = operators.pop();
            if (op == '(') {
                throw new IllegalArgumentException("Unbalanced parentheses in expression: " + infix);
            }
            output.append(op).append(' ');
        }

        String result = output.toString().trim();
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Empty postfix expression");
        }
        return result;
    }

    /**
     * Evaluates a numeric space-separated postfix expression.
     *
     * @param postfix the postfix expression string
     * @return the computed numeric result
     * @throws IllegalArgumentException if the expression is invalid or divides by zero
     */
    public static double evaluatePostfix(String postfix) {
        if (postfix == null || postfix.isBlank()) {
            throw new IllegalArgumentException("Empty postfix expression");
        }

        LinkedStack<Double> values = new LinkedStack<>();
        String[] tokens = postfix.trim().split("\\s+");

        for (String token : tokens) {
            if (token.length() == 1 && isOperator(token.charAt(0))) {
                if (values.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression: insufficient operands");
                }
                double b = values.pop();
                double a = values.pop();
                char op = token.charAt(0);
                double res = switch (op) {
                    case '+' -> a + b;
                    case '-' -> a - b;
                    case '*' -> a * b;
                    case '/' -> {
                        if (b == 0.0) {
                            throw new IllegalArgumentException("Cannot divide by zero");
                        }
                        yield a / b;
                    }
                    case '^' -> Math.pow(a, b);
                    default -> throw new IllegalArgumentException("Unsupported operator: " + op);
                };
                values.push(res);
            } else {
                try {
                    values.push(Double.parseDouble(token));
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Invalid numeric token in postfix expression: " + token, ex);
                }
            }
        }

        if (values.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression: leftover operands");
        }
        return values.pop();
    }

    /**
     * Converts a numeric infix expression to postfix and evaluates it.
     *
     * @param infix the numeric infix expression
     * @return the computed numeric result
     */
    public static double evaluateInfix(String infix) {
        return evaluatePostfix(toPostfix(infix));
    }
}
