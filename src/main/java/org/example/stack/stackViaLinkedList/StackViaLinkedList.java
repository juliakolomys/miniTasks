package org.example.stack.stackViaLinkedList;

import java.util.LinkedList;

public class StackViaLinkedList {
    public static void main(String[] args) {

        LinkedList<Integer> stack = new LinkedList<>();


        stack.push(1);
        stack.push(2);
        stack.push(3);


        System.out.println("Top element: " + stack.peek());


        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());

        System.out.println("Stack after popping: " + stack);

        System.out.println("Is stack empty? " + stack.isEmpty());

        stack.addFirst(0);
        System.out.println("First element: " + stack.getFirst());
        System.out.println("Stack now: " + stack);
    }
}
