package org.example.treeSet;

import java.util.TreeSet;

public class TreeSetImpl {
    public static void main(String[] args) {
//TODO
// Create a TreeSet and add elements to it. Then, print the elements in sorted order.
        TreeSet<String> fruits = new TreeSet<>();


        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Grapes");


        fruits.add("Apple");

        System.out.println("Fruits in sorted order:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
