package onetomany;

import java.util.*;
import javax.persistence.*;

@Entity
public class Vehicle {
	
	@Id
	int vid;
	String vname,colour;
	
	@ManyToOne
	User u;

	public int getVid() {
		return vid;
	}

	public void setVid(int vid) {
		this.vid = vid;
	}

	public String getVname() {
		return vname;
	}

	public void setVname(String vname) {
		this.vname = vname;
	}

	public String getColour() {
		return colour;
	}

	public void setColour(String colour) {
		this.colour = colour;
	}

	public User getU() {
		return u;
	}

	public void setU(User u) {
		this.u = u;
	}
	
	
}
