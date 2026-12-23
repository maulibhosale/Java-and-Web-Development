package com.hibdemo;

import javax.persistence.*;

@Entity
public class Student {

    @Id
    int rollNo;

    String name;
    String city;
    String email;
    double marks;

    public Student(int rollNo, String name, String city, String email, double marks) {
        super();
        this.rollNo = rollNo;
        this.name = name;
        this.city = city;
        this.email = email;
        this.marks = marks;
    }
}