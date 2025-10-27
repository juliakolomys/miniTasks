package org.example.LinkedList;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListUsage {
    public static void main(String[] args) {
//TODO
// Create a LinkedList and perform various operations like add, remove, and iterate over it.

        LinkedList<String> list = new LinkedList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.addFirst("Mango");
        list.addLast("Orange");

        System.out.println(list);

        list.remove("Banana");
        list.removeLast();

        System.out.println("LinkedList after removing element: " + list);

        for (String fruit : list) {
            System.out.println(fruit);
        }

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("First element: " + list.getFirst());
        System.out.println("Last element: " + list.getLast());

    }
}
