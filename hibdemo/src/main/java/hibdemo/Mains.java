package hibdemo;
import java.util.Scanner;

import org.hibernate.*;
import org.hibernate.cfg.*;

public class Mains {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of users:");
        int n = sc.nextInt();

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(User.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session s = factory.openSession();

        Transaction t = s.beginTransaction();

        for (int i = 1; i <= n; i++) {

            User u = new User();

            System.out.println("Enter User ID:");
            u.setId(sc.nextInt());

            sc.nextLine();

            System.out.println("Enter User Name:");
            u.setName(sc.nextLine());

            System.out.println("Enter Email:");
            u.setEmail(sc.nextLine());

            System.out.println("Enter Password:");
            u.setPassword(sc.nextLine());

            s.save(u);
        }

        t.commit();

        s.close();
        factory.close();
        sc.close();

        System.out.println("Users Inserted Successfully!");
    }
}