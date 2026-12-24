[Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | **[ Stack ]** | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md)

---

# Module: `algodat.stack`

Generic LIFO stack ADT (`Stack<T>`), singly-linked implementation (`LinkedStack<T>`), and expression converter/evaluator (`InfixToPostfix`) upgraded from the original repository's `Expression.java`, `StackOp.java`, and `StackNum.java`.

## Overview

| Type | Kind | Backing Structure | Key Features |
| --- | --- | --- | --- |
| `Stack<T>` | Interface | — | LIFO contract (`push`, `pop`, `peek`, `isEmpty`, `size`, `clear`) |
| `LinkedStack<T>` | Class (`implements Stack<T>`) | `SinglyLinkedList<T>` | O(1) operations via `prepend` / `removeFirst` |
| `InfixToPostfix` | Utility Class | `LinkedStack<Character>` & `LinkedStack<Double>` | Multi-digit, decimals, unary `-`, identifiers, right-associative `^`, strict error exceptions |

## API Reference

### `Stack<T>` / `LinkedStack<T>`

| Method | Return Type | Description |
| --- | --- | --- |
| `push(T value)` | `void` | Pushes an element onto the top of the stack. |
| `pop()` | `T` | Removes and returns the top element; throws `NoSuchElementException` if empty. |
| `peek()` | `T` | Returns the top element without removing it; throws `NoSuchElementException` if empty. |
| `isEmpty()` / `size()` | `boolean` / `int` | Emptiness check and current element count. |
| `clear()` | `void` | Removes all elements. |
| `printStack()` | `void` | Prints stack elements from top to bottom (`LinkedStack`). |

### `InfixToPostfix`

| Method | Return Type | Description |
| --- | --- | --- |
| `toPostfix(String infix)` | `String` | Converts infix expression to trimmed space-separated postfix notation. |
| `evaluatePostfix(String postfix)` | `double` | Evaluates a numeric postfix expression; throws `IllegalArgumentException` on errors or division by zero. |
| `evaluateInfix(String infix)` | `double` | Convenience wrapper calling `evaluatePostfix(toPostfix(infix))`. |

Supported operators (precedence high → low):

1. `^` (precedence 3, **right-associative**)
2. `*`, `/` (precedence 2, left-associative)
3. `+`, `-` (precedence 1, left-associative)

## Time & Space Complexity

| Operation | Time | Space |
| --- | --- | --- |
| `LinkedStack.push` / `pop` / `peek` | O(1) | O(1) |
| `LinkedStack.isEmpty` / `size` / `clear` | O(1) | O(1) |
| `InfixToPostfix.toPostfix(expr)` | O(n) | O(n) |
| `InfixToPostfix.evaluatePostfix(expr)` | O(n) | O(n) |
| `InfixToPostfix.evaluateInfix(expr)` | O(n) | O(n) |

## Usage Example

```java
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;

LinkedStack<String> stack = new LinkedStack<>();
stack.push("A");
stack.push("B");
String top = stack.pop(); // "B"

String postfix = InfixToPostfix.toPostfix("(-5 + 11) * (2.5 + 1.5)"); // "-5 11 + 2.5 1.5 + *"
double result = InfixToPostfix.evaluatePostfix(postfix);              // 24.0
String symbolic = InfixToPostfix.toPostfix("A + B * (C ^ D - E)");    // "A B C D ^ E - * +"
```

## Run Demo

```powershell
# PowerShell
java -cp out algodat.demo.StackDemo
```

```bash
# Bash
java -cp out algodat.demo.StackDemo
```

---

[← Sorting](SORTING.md) | [Home](../README.md) | [Queue →](QUEUE.md)
