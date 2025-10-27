package org.example.hashset;

import java.util.HashSet;

public class CheckIfExistHashSet {
    public static void main(String[] args) {
    // Write a program to check if a particular element exists in a HashSet.
        HashSet<String> id = new HashSet<>();

        id.add("111");
        id.add("123");
        id.add("133");

        String elementToCheck = "123";

        String result = id.contains(elementToCheck)
                ? elementToCheck + " exists"
                : elementToCheck + " doesnт exist";

        System.out.println(result);
    }
}
