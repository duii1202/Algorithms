package edu.princeton.cs.algs4.StackAndQueue;

import edu.princeton.cs.algs4.LinkedStack;

public class BalancedBrackets {
    public static void main(String[] args) {
        String input = "{[()]}";
        System.out.println(isBalanced(input)); // true

        input = "{[(])}";
        System.out.println(isBalanced(input)); // false
    }

    public static boolean isBalanced(String str) {
        LinkedStack<Character> stack = new LinkedStack<>();

        for (char c : str.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (!matches(top, c)) return false;
            }
        }

        return stack.isEmpty();
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }
}
