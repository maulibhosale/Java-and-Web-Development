package manytomany;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
	
	public static void main(String[] args) {
		
		Student s1 = new Student();
		s1.setName("Mauli");
		s1.setGrade("5th");
		
		Student s2 = new Student();
		s2.setName("Omkar");
		s2.setGrade("6th");
		
		Course c1 = new Course();
		c1.setCname("FSD");
		
		Course c2 = new Course();
		c2.setCname("DSA");
		
		s1.getColist().add(c1);
		s1.getColist().add(c2);
		s2.getColist().add(c1);
		s2.getColist().add(c2);
		
		c1.getStlist().add(s1);
		c1.getStlist().add(s2);
		c2.getStlist().add(s1);
		c2.getStlist().add(s2);
		
		Configuration cfg = new Configuration().configure().addAnnotatedClass(Course.class).addAnnotatedClass(Student.class);
	    Session s = cfg.buildSessionFactory().openSession();
	    Transaction t = s.beginTransaction();
	    s.save(s1);
	    s.save(s2);
	    s.save(c1);
	    s.save(c2);
	    t.commit();
	    s.close();
	    System.out.println("Done");
		
	}

}
