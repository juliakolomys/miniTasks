package org.example.stack.stackViaADQ;

import java.util.ArrayDeque;

public class StackViaADQ {
    public static void main(String[] args) {
//TODO
// Implement a Stack using the ArrayDeque class.
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println("Top element: " + stack.peek());

        System.out.println("Bottom element: " + stack.peekLast());


        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());


        System.out.println("Stack after popping: " + stack);


        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}
