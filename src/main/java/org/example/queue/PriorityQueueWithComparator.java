package org.example.queue;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueWithComparator {
    public static void main(String[] args) {
//TODO
// Implement a priority queue using a custom comparator.
        PriorityQueue<Integer> pq = new PriorityQueue<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return Integer.compare(b, a);
            }
        });

        pq.add(11);
        pq.add(7);
        pq.add(23);
        pq.add(15);


        System.out.println("From max to min:");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
