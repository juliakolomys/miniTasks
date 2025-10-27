package org.example.priorityQueue.stackViaPQ;

import java.util.PriorityQueue;

public class StackViaPQ<T> {
    private PriorityQueue<StackElement<T>> pq;
    private int counter = 0;

    public StackViaPQ() {
        pq = new PriorityQueue<>((e1, e2) -> Integer.compare(e2.index, e1.index));
    }

    public void push(T value) {
        pq.offer(new StackElement<>(value, counter++));
    }

    public T pop() {
        StackElement<T> element = pq.poll();
        return (element != null) ? element.value : null;
    }

    public boolean isEmpty() {
        return pq.isEmpty();
    }

    public static void main(String[] args) {
        StackViaPQ<String> stack = new StackViaPQ<>();

        stack.push("1");
        stack.push("2");
        stack.push("3");

        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}