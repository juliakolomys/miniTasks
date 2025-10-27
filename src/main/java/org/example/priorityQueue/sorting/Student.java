package org.example.priorityQueue.sorting;

public class Student implements Comparable<Student>{

    public String name;
    public String surname;

    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public String getName() {
        return name;
    }


    public String getSurname() {
        return surname;
    }

    @Override
    public String toString() {
        return name + " " +  surname;
    }

    @Override
    public int compareTo(Student o) {
        int surnameCompare = this.surname.compareTo(o.surname);
        if (surnameCompare == 0) {
            return this.name.compareTo(o.name);
        }
        return surnameCompare;
    }
}
