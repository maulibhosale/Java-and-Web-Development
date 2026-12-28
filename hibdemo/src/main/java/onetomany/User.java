package onetomany;

import java.util.*;
import javax.persistence.*;

@Entity
public class User {
	@Id
	int uid;
	String uname, address;
	
	@OneToMany(mappedBy = "u")
	List<Vehicle>li=new ArrayList<Vehicle>();

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Vehicle> getLi() {
		return li;
	}

	public void setLi(List<Vehicle> li) {
		this.li = li;
	}
	
}
