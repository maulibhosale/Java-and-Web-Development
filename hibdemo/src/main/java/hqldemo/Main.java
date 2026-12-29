package hqldemo;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        Tester t1 = new Tester();
        t1.setId(3);
        t1.setName("Shiv");
        t1.setAddress("Pcmc");
        t1.setSalary(34567.78);

        Tester t2 = new Tester();
        t2.setId(4);
        t2.setName("shravan");
        t2.setAddress("Delhi");
        t2.setSalary(55012.38);

        Session s = new Configuration().configure().addAnnotatedClass(Tester.class).buildSessionFactory().openSession();
        Transaction t = s.beginTransaction();
        s.save(t1);
        s.save(t2);
        t.commit();
        s.close();
    }
}
