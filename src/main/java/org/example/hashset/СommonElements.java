package org.example.hashset;

import java.util.ArrayList;
import java.util.HashSet;

public class СommonElements {
    public static void main(String[] args) {

//TODO
//Write a program to find the common elements between two ArrayLists.

        ArrayList<String> list1 = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        list1.add("1");
        list1.add("2");
        list1.add("3");

        list2.add("2");
        list2.add("3");
        list2.add("4");

        HashSet<String> set1 = new HashSet<>(list1);

        set1.retainAll(list2);

        System.out.println("Common elements: " + set1);
    }
}
