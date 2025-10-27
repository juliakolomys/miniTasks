package org.example.hashset;

import java.util.Map;
import java.util.TreeMap;

public class WordFrequency {
    public static void main(String[] args) {
//TODO
// Create a TreeMap to store the mappings of words to their frequencies in a given text.
        String text = "Java is the best. Java. Java. Java";

        String[] words = text.toLowerCase().split("\\W+");

        TreeMap<String, Integer> wordCount = new TreeMap<>();

        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
