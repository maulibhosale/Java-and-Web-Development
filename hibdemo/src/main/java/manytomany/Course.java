package manytomany;

import java.util.*;
import javax.persistence.*;

@Entity
public class Course {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int cid;
	String cname;
	
	@ManyToMany
	List<Student>stlist=new ArrayList<Student>();

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getCname() {
		return cname;
	}

	public void setCname(String cname) {
		this.cname = cname;
	}

	public List<Student> getStlist() {
		return stlist;
	}

	public void setStlist(List<Student> stlist) {
		this.stlist = stlist;
	}
	
}
