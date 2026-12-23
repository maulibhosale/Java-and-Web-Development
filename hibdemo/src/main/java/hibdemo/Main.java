package hibdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibdemo.Student;

public class Main {

	public static void main(String[] args) {
		Manager m = new Manager();
		m.setId(103);
		m.setName("Mauli");
		m.setDept("Finance");
		m.setSalary(15623.45);
		
		Manager m1 = new Manager();
		m1.setId(104);
		m1.setName("Rohan");
		m1.setDept("Developer");
		m1.setSalary(55623.45);
		
		Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Manager.class);
        SessionFactory factory = cfg.buildSessionFactory();
        Session s = factory.openSession();
        Transaction t = s.beginTransaction();

        //s.save(m);
        //s.save(m1);
        //s.update(m);
        //s.saveOrUpdate(m1);
        s.delete(m1);
        t.commit();
        s.close();
        
	}
}
