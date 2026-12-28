package hibdemo;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class StudentMain {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student.class);

        Session s = cfg.buildSessionFactory().openSession();

        // CREATE
        Transaction t = s.beginTransaction();

        Student st = new Student();

        st.setStudentName("Mauli");
        st.setEmail("mauli@gmail.com");
        st.setCourse("Computer Engineering");
        st.setMobileNumber("9876543210");

        s.save(st);

        t.commit();

        System.out.println("Student Saved Successfully!");

        // READ
        t = s.beginTransaction();

        Student st1 = s.get(Student.class, 1);

        if (st1 != null) {

            System.out.println("Student ID: " + st1.getStudentId());
            System.out.println("Name: " + st1.getStudentName());
            System.out.println("Email: " + st1.getEmail());
            System.out.println("Course: " + st1.getCourse());
            System.out.println("Mobile: " + st1.getMobileNumber());

        } else {
            System.out.println("Student Not Found!");
        }

        t.commit();

        // UPDATE
        t = s.beginTransaction();

        Student st2 = s.get(Student.class, 1);

        if (st2 != null) {

            st2.setCourse("Information Technology");
            st2.setMobileNumber("9999999999");

            System.out.println("Student Updated Successfully!");

        } else {
            System.out.println("Student Not Found!");
        }

        t.commit();

        // DELETE
        t = s.beginTransaction();

        Student st3 = s.get(Student.class, 1);

        if (st3 != null) {

            s.delete(st3);

            System.out.println("Student Deleted Successfully!");

        } else {
            System.out.println("Student Not Found!");
        }

        t.commit();

        s.close();
    }
}