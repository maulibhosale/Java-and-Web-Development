package hibdemo;

import java.time.LocalDate;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class LibraryMain {

    public static void main(String[] args) {

        LibraryCard c1 = new LibraryCard();
        c1.setCardCode("LIB101");
        c1.setValidTill(LocalDate.of(2027, 12, 31));

        LibraryCard c2 = new LibraryCard();
        c2.setCardCode("LIB102");
        c2.setValidTill(LocalDate.of(2027, 12, 31));

        LibraryCard c3 = new LibraryCard();
        c3.setCardCode("LIB103");
        c3.setValidTill(LocalDate.of(2027, 12, 31));

        Member m1 = new Member();
        m1.setMemberName("Rahul");
        m1.setEmail("rahul@gmail.com");
        m1.setLibraryCard(c1);

        Member m2 = new Member();
        m2.setMemberName("Priya");
        m2.setEmail("priya@gmail.com");
        m2.setLibraryCard(c2);

        Member m3 = new Member();
        m3.setMemberName("Amit");
        m3.setEmail("amit@gmail.com");
        m3.setLibraryCard(c3);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        cfg.addAnnotatedClass(Member.class);
        cfg.addAnnotatedClass(LibraryCard.class);

        Session s = cfg.buildSessionFactory().openSession();

        Transaction t = s.beginTransaction();

        s.save(c1);
        s.save(c2);
        s.save(c3);

        s.save(m1);
        s.save(m2);
        s.save(m3);

        t.commit();

        Member m = s.get(Member.class, 1);

        if (m != null) {
            System.out.println("Member: " + m.getMemberName());
            System.out.println("Email: " + m.getEmail());
            System.out.println("Card: " +
                    m.getLibraryCard().getCardCode());
        }

        s.close();
    }
}