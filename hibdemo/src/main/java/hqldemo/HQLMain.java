package hqldemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import org.hibernate.query.Query;

public class HQLMain {
	
	public static void main(String[] args) {
		 Session s = new Configuration().configure().addAnnotatedClass(Tester.class).buildSessionFactory().openSession();
	     Transaction t = s.beginTransaction();
	     
	     Query<Tester> q1 = s.createQuery("from Tester", Tester.class);
	     List<Tester> l1 = q1.list();
	     for(Tester t1:l1) {
	    	 System.out.println(t1);
	     }
	     
	     Query q2 = s.createQuery("select name from Tester where id=1");
	     String name = (String) q2.uniqueResult();
	     System.out.println(name);
	     
	     Query<Tester> q3 = s.createQuery("from Tester where salary >40000", Tester.class);
	     List<Tester> t2 = q3.list();
	     for(Tester li1 : t2) {
	            System.out.println(li1);
	     }
	     
	     Query<Tester>q4 = s.createQuery("from Tester where id=:a", Tester.class);
	     q4.setParameter("a", 3);
	     List<Tester> li2 = q4.list();
	     for (Tester t3 : li2) {
	            System.out.println(t3);
	     }
	     
	     Query<String>q5 = s.createQuery("select name from Tester", String.class);
	     List<String> li3 = q5.list();
	     for (String t3 : li3) {
	            System.out.println(t3);
	     }
	     
	     Query q6 = s.createQuery("update Tester set name='Mauli' where id = 1");
	     //int result = q6.executeUpdate();
	     //System.out.println(result);
	     
	     Query q7 = s.createQuery("delete from Tester where id = 4");
	     int result1 = q7.executeUpdate();
	     System.out.println(result1);
	     
	     Query<Double> q8 = s.createQuery("select min(salary) from Tester", Double.class);
	     Double res = q8.uniqueResult();
	     System.out.println(res);
	     
	     t.commit();
	     s.close();
	}

}
