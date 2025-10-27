package org.example.priorityQueue.sorting;

import java.util.PriorityQueue;

public class SortedPriorityQueue {
    public static void main(String[] args) {
//TODO
// Implement a PriorityQueue and add elements to it. Then, print the elements in sorted order.

        PriorityQueue<Student> students = new PriorityQueue<>();



        students.offer(new Student("Julia", "Kolomys"));
        students.offer(new Student("Olive", "Smith"));
        students.offer(new Student("Harry", "Potter"));

        System.out.println("Students in sorted order by surname:");
        while (!students.isEmpty()) {
            Student s = students.poll();
            System.out.println(s.getName() + " " + s.getSurname());
        }

    }
}


