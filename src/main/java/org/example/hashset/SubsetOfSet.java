package org.example.hashset;

import java.util.HashSet;

public class SubsetOfSet {
    public static void main(String[] args) {
 //TODO
 // Write a program to check if a HashSet is a subset of another HashSet

        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        set1.add(1);
        set1.add(2);
        set1.add(3);

        set2.add(1);
        set2.add(2);
        set2.add(3);

        if (set1.equals(set2)) {
            System.out.println("Sets are equal");
        } else if (set1.containsAll(set2)) {
            System.out.println("Set2 is a subset of set1");
        } else if (set2.containsAll(set1)) {
            System.out.println("Set1 is a subset of set2");
        } else {
            System.out.println("There is no such relations");
        }


    }
}
