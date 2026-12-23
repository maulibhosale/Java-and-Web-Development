package com.hibdemo;

import org.hibernate.*;
import org.hibernate.cfg.*;

public class Mains {

    public static void main(String[] args) {

        Student s1 = new Student(1, "Amit", "Pune", "amit@gmail.com", 85.5);
        Student s2 = new Student(2, "Rahul", "Mumbai", "rahul@gmail.com", 90.5);
        Student s3 = new Student(3, "Priya", "Delhi", "priya@gmail.com", 78.5);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session s = factory.openSession();

        Transaction t = s.beginTransaction();

        s.save(s1);
        s.save(s2);
        s.save(s3);

        t.commit();

        s.close();
        factory.close();

        System.out.println("Student Records Inserted Successfully!");
    }
}