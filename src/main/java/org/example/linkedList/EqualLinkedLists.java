package org.example.LinkedList;

import java.util.LinkedList;

public class EqualLinkedLists {
    public static void main(String[] args) {
//TODO
// Write a program to check if two LinkedLists are equal.

        LinkedList<String> list1 = new LinkedList<>();
        list1.add("a");
        list1.add("b");
        list1.add("c");

        LinkedList<String> list2 = new LinkedList<>();
        list2.add("b");
        list2.add("c");
        list2.add("d");

        LinkedList<String> list3 = new LinkedList<>();
        list3.add("a");
        list3.add("b");
        list3.add("c");

        System.out.println(list1);
        System.out.println(list2);
        System.out.println(list3);

        System.out.println("list1 equal to list2? " + list1.equals(list2));
        System.out.println("list1 equal to list3? " + list1.equals(list3));

    }
}
