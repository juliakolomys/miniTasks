package org.example.TreeMap;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapSorting {
    public static void main(String[] args) {
//TODO
//Create a TreeMap and add elements to it. Then, print the elements in sorted order of keys.

        TreeMap<Integer, String> tm = new TreeMap<>();

        tm.put(3, "Olive");
        tm.put(2, "Nick");
        tm.put(1, "Tim");
        tm.put(4, "Jane");

        System.out.println("Elements in sorted order of keys:");
        for (Map.Entry<Integer, String> entry : tm.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

    }
}
