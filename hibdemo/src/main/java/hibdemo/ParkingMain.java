package hibdemo;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class ParkingMain {

    public static void main(String[] args) {

        ParkingSlot p1 = new ParkingSlot();
        p1.setSlotNumber("A101");
        p1.setFloor(1);

        ParkingSlot p2 = new ParkingSlot();
        p2.setSlotNumber("A102");
        p2.setFloor(2);

        Employees e1 = new Employees();
        e1.setEmployeeName("Rahul");
        e1.setEmail("rahul@gmail.com");
        e1.setParkingSlot(p1);

        Employees e2 = new Employees();
        e2.setEmployeeName("Priya");
        e2.setEmail("priya@gmail.com");
        e2.setParkingSlot(p2);

        Employees e3 = new Employees();
        e3.setEmployeeName("Amit");
        e3.setEmail("amit@gmail.com");
        e3.setParkingSlot(null);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        cfg.addAnnotatedClass(Employees.class);
        cfg.addAnnotatedClass(ParkingSlot.class);

        Session s = cfg.buildSessionFactory().openSession();

        Transaction t = s.beginTransaction();

        s.save(p1);
        s.save(p2);

        s.save(e1);
        s.save(e2);
        s.save(e3);

        t.commit();

        Employees emp = s.get(Employees.class, 3);

        if (emp != null) {

            System.out.println("Employee: " + emp.getEmployeeName());

            if (emp.getParkingSlot() != null) {
                System.out.println("Parking Slot: " +
                        emp.getParkingSlot().getSlotNumber());
            } else {
                System.out.println("No Parking Slot Assigned");
            }
        }

        s.close();
    }
}