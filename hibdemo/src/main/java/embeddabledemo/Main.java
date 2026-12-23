package embeddabledemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import hibdemo.Users;

public class Main {
	
	public static void main(String[] args) {
		Address ad = new Address();
		ad.setCity("Pune");
		ad.setState("Maharashtra");
		ad.setCountry("India");
		
		Developer d = new Developer();
		d.setName("Pranit");
		d.setTech("Java");
		d.setAddress(ad);
		
		
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Developer.class);
	    Session s = cfg.buildSessionFactory().openSession();
	    Transaction t = s.beginTransaction();
	    s.save(d);
	    t.commit();
	    s.close();
	}

}
