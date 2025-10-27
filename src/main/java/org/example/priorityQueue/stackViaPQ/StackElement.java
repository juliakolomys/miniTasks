package org.example.priorityQueue.stackViaPQ;

public class StackElement<T> {
    T value;
    int index;

    public StackElement(T value, int index) {
        this.value = value;
        this.index = index;
    }
}
