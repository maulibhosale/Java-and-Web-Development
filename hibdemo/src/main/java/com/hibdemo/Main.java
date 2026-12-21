package com.hibdemo;

import org.hibernate.*;
import org.hibernate.cfg.*;

public class Main {
	
	public static void main(String[] args) {
		Employee e1 = new Employee(101, "Ram", "Pune", "r@gmail.com", 45000);
		Employee e2 = new Employee(102, "Ramesh", "PCMC", "ramesh@gmail.com", 5000);
		Employee e3 = new Employee(103, "Ramu", "Delhi", "ra@gmail.com", 15000);
		
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Employee.class);
		SessionFactory factory = cfg.buildSessionFactory();
		Session s = factory.openSession();
		Transaction t = s.beginTransaction();
		s.save(e1);
		s.save(e2);
		s.save(e3);
		t.commit();
		s.close();
		factory.close();

		System.out.println("Done");
	}

}
