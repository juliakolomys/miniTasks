package org.example.stack.originalStack;

public class Stack {
    public static void main(String[] args) {
//TODO
//Implement a Stack using the Stack class in Java.Implement a Stack using the Stack class in Java.
        java.util.Stack<Integer> stack = new java.util.Stack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println("Stack: " + stack);

        System.out.println("Top element: " + stack.peek());

        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());

        System.out.println("Stack after popping: " + stack);

        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}

