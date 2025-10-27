package org.example.TreeMap;

import java.util.Map;
import java.util.TreeMap;

public class SortingBooks {
    public static void main(String[] args) {
//TODO
// Create a TreeMap to store the mappings of book titles to their authors.

        TreeMap<String, String> booksAuthors = new TreeMap<>();

        booksAuthors.put("Kobzar", "T. Shevchenko");
        booksAuthors.put("The last camellia",  "Sarah Jio");
        booksAuthors.put("Harry Potter", "J.K. Rowling");

        System.out.println("Books in sorted order by title:");
        for (Map.Entry<String, String> entry : booksAuthors.entrySet()) {
            System.out.println(entry.getKey() + " ~ " + entry.getValue());
        }

    }
}
