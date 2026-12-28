package hibdemo;

import java.time.LocalDate;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class EmployeeMain {

    public static void main(String[] args) {

        IdCard c1 = new IdCard();
        c1.setCardNumber("ID101");
        c1.setIssueDate(LocalDate.now());

        IdCard c2 = new IdCard();
        c2.setCardNumber("ID102");
        c2.setIssueDate(LocalDate.now());

        IdCard c3 = new IdCard();
        c3.setCardNumber("ID103");
        c3.setIssueDate(LocalDate.now());

        Employee e1 = new Employee();
        e1.setEmployeeName("Rahul");
        e1.setDepartment("IT");
        e1.setIdCard(c1);

        Employee e2 = new Employee();
        e2.setEmployeeName("Priya");
        e2.setDepartment("HR");
        e2.setIdCard(c2);

        Employee e3 = new Employee();
        e3.setEmployeeName("Amit");
        e3.setDepartment("Finance");
        e3.setIdCard(c3);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        cfg.addAnnotatedClass(Employee.class);
        cfg.addAnnotatedClass(IdCard.class);

        Session s = cfg.buildSessionFactory().openSession();

        Transaction t = s.beginTransaction();

        s.save(c1);
        s.save(c2);
        s.save(c3);

        s.save(e1);
        s.save(e2);
        s.save(e3);

        t.commit();

        // Retrieve Employee
        Employee emp = s.get(Employee.class, 1);

        if (emp != null) {
            System.out.println("Employee: " + emp.getEmployeeName());
            System.out.println("Department: " + emp.getDepartment());
            System.out.println("Card Number: " +
                    emp.getIdCard().getCardNumber());
        }

        s.close();
    }
}