package org.example.sms;

public class Student {
    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void show() {
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age);
    }
}
