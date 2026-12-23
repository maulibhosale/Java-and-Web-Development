package onetoone;

import javax.persistence.*;

@Entity
public class Passport {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int passid;
	String passnum;
	@OneToOne
	Person p;
	public int getPassid() {
		return passid;
	}
	public void setPassid(int passid) {
		this.passid = passid;
	}
	public String getPassnum() {
		return passnum;
	}
	public void setPassnum(String passnum) {
		this.passnum = passnum;
	}
	public Person getP() {
		return p;
	}
	public void setP(Person p) {
		this.p = p;
	}

}
