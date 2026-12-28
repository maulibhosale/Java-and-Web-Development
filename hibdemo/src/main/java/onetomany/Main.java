package onetomany;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
	
	public static void main(String[] args) {
		User u = new User();
		u.setUid(101);
		u.setUname("Sunil");
		u.setAddress("Pune");
		
		Vehicle v1 = new Vehicle();
		v1.setVid(1);
		v1.setVname("Car");
		v1.setColour("black");
		
		Vehicle v2 = new Vehicle();
		v2.setVid(2);
		v2.setVname("Scooter");
		v2.setColour("White");
		
		u.getLi().add(v1);
		u.getLi().add(v2);
		v1.setU(u);
		v2.setU(u);
		
		
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Vehicle.class).addAnnotatedClass(User.class);
	    Session s = cfg.buildSessionFactory().openSession();
	    Transaction t = s.beginTransaction();
	    s.save(u);
	    s.save(v1);
	    s.save(v2);
	    t.commit();
	    s.close();
	    System.out.println("Done");
	    
	}

}
