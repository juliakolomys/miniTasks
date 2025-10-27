package org.example.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class QueueViaADQ {
    public static void main(String[] args) {
//TODO
// Implement a Queue using the ArrayDeque class.

        Deque<String> deque = new ArrayDeque<>();

        deque.addFirst("1");
        deque.addLast("2");
        deque.addFirst("0");
        deque.addLast("3");

        System.out.println("Deque after adding elements: " + deque);


        System.out.println("First element " + deque.peekFirst());
        System.out.println("Last element: " + deque.peekLast());


        System.out.println("Removed from head: " + deque.removeFirst());
        System.out.println("Removed from tail: " + deque.removeLast());

        System.out.println("Deque after removals: " + deque);


        deque.offerFirst("New first");
        deque.offerLast("New last");

        System.out.println("Deque after offering new elements: " + deque);

        System.out.println("Is deque empty? " + deque.isEmpty());

    }
}
