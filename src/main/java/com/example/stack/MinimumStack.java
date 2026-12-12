package com.example.stack;

import java.util.*;

public class MinimumStack {

    static class MinStack {

        private Stack<Integer> stack;
        private Stack<Integer> minStack;

        // Constructor
        public MinStack() {
            stack = new Stack<>();
            minStack = new Stack<>();
        }

        // Push value
        public void push(int val) {

            stack.push(val);

            if (minStack.isEmpty() || val <= minStack.peek()) {
                minStack.push(val);
            }
        }

        // Remove top value
        public void pop() {

            if (stack.peek().equals(minStack.peek())) {
                minStack.pop();
            }

            stack.pop();
        }

        // Get top value
        public int top() {
            return stack.peek();
        }

        // Get minimum value
        public int getMin() {
            return minStack.peek();
        }
    }

    public static void main(String[] args) {

        MinStack minStack = new MinStack();

        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);

        System.out.println("Minimum: " + minStack.getMin());

        // Remove top
        minStack.pop();

        // Get top
        System.out.println("Top: " + minStack.top());

        // Get minimum again
        System.out.println("Minimum: " + minStack.getMin());
    }
}
