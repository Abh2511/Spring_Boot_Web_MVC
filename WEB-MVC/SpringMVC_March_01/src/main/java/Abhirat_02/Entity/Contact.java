package Abhirat_02.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Contact {
	
	@Id
	@GeneratedValue
	private Integer cid;
	
	private String name;
	
	private String phno;

	/**
	 * @return the cid
	 */
	public Integer getCid() {
		return cid;
	}

	/**
	 * @param cid the cid to set
	 */
	public void setCid(Integer cid) {
		this.cid = cid;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the phno
	 */
	public String getPhno() {
		return phno;
	}

	/**
	 * @param phno the phno to set
	 */
	public void setPhno(String phno) {
		this.phno = phno;
	}

	@Override
	public String toString() {
		return "Contact [" + (cid != null ? "cid=" + cid + ", " : "") + (name != null ? "name=" + name + ", " : "")
				+ (phno != null ? "phno=" + phno : "") + "]";
	}
	
	

}
