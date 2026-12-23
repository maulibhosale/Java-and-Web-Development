package hibdemo;

import javax.persistence.*;

@Entity
@Table (name = "userdemo")
public class Users {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column (name = "username",nullable=false)
	String name;
	@Column (name = "usercity")
	String city;
	@Column (name = "useremail",unique=true,nullable=false)
	String email;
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
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
}
