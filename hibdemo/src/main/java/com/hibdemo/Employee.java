package com.hibdemo;

import javax.persistence.*;


@Entity
public class Employee {
	@Id
	int id;
	String name;
	String address;
	String email;
	double salary;
	
	public Employee(int id, String name, String address, String email, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.email = email;
		this.salary = salary;
	}
	
}
