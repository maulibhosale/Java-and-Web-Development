package hibdemo;

import java.time.LocalDate;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class PassportMain {

    public static void main(String[] args) {

        Passport p1 = new Passport();
        p1.setPassportNumber("PASS101");
        p1.setIssueDate(LocalDate.now());
        p1.setExpiryDate(LocalDate.of(2036, 12, 28));

        Passport p2 = new Passport();
        p2.setPassportNumber("PASS102");
        p2.setIssueDate(LocalDate.now());
        p2.setExpiryDate(LocalDate.of(2036, 12, 28));

        Passport p3 = new Passport();
        p3.setPassportNumber("PASS103");
        p3.setIssueDate(LocalDate.now());
        p3.setExpiryDate(LocalDate.of(2036, 12, 28));

        Citizen c1 = new Citizen();
        c1.setCitizenName("Rahul");
        c1.setDateOfBirth(LocalDate.of(2000, 5, 10));
        c1.setPassport(p1);
        p1.setCitizen(c1);

        Citizen c2 = new Citizen();
        c2.setCitizenName("Priya");
        c2.setDateOfBirth(LocalDate.of(2001, 8, 15));
        c2.setPassport(p2);
        p2.setCitizen(c2);

        Citizen c3 = new Citizen();
        c3.setCitizenName("Amit");
        c3.setDateOfBirth(LocalDate.of(1999, 2, 20));
        c3.setPassport(p3);
        p3.setCitizen(c3);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        cfg.addAnnotatedClass(Citizen.class);
        cfg.addAnnotatedClass(Passport.class);

        Session s = cfg.buildSessionFactory().openSession();

        Transaction t = s.beginTransaction();

        s.save(p1);
        s.save(p2);
        s.save(p3);

        s.save(c1);
        s.save(c2);
        s.save(c3);

        t.commit();

        // Retrieve Passport and access Citizen
        Passport p = s.get(Passport.class, 1);

        if (p != null) {
            System.out.println("Passport: " + p.getPassportNumber());
            System.out.println("Citizen: " +
                    p.getCitizen().getCitizenName());
        }

        s.close();
    }
}