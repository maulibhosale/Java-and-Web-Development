package hibdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UMain {
	
	public static void main(String[] args) {
		Users u = new Users();
		u.setName("Mauli");
		u.setCity("PCMC");
		u.setEmail("m@gmail.com");
		
		Users u1 = new Users();
		u1.setName("Rohan");
		u1.setCity("Pune");
		u1.setEmail("r@gmail.com");
		
		
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Users.class);
		SessionFactory sf = cfg.buildSessionFactory();
	    Session s = sf.openSession();
	    Transaction t = s.beginTransaction();
	    s.save(u);
	    s.save(u1);
	    t.commit();
	    s.close();
	    sf.close();
	}

}
