package manytomany;

import java.util.*;
import javax.persistence.*;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int sid;
	String name,grade;
	
	@ManyToMany(mappedBy = "stlist")
	List<Course>colist=new ArrayList<Course>();

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public List<Course> getColist() {
		return colist;
	}

	public void setColist(List<Course> colist) {
		this.colist = colist;
	}

}
