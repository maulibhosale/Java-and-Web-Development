package onetoone;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import embeddabledemo.Developer;

public class Main {
	
	public static void main(String[] args) {
		
		Passport p = new Passport();
		p.setPassnum("ABCD123456");
		
		Person per= new Person();
		per.setName("Mauli");
		
		p.setP(per);
		per.setPp(p);
		
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Person.class).addAnnotatedClass(Passport.class);
	    Session s = cfg.buildSessionFactory().openSession();
	    Transaction t = s.beginTransaction();
	    s.save(p);
	    s.save(per);
	    t.commit();
	    s.close();
	    
	}

}
