package hqldemo;

import javax.persistence.*;

@Entity
public class Tester {

	@Id
	int id;
	String name, address;
	double salary;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Tester [id=" +id+ ", name=" +name+ ", address=" +address+ ", salary=" +salary+ "]";
	}
}
