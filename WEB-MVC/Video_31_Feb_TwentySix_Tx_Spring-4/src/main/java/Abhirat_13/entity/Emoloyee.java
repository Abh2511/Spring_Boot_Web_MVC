package Abhirat_13.entity;

import java.util.List;

import org.springframework.data.repository.cdi.Eager;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "emp_tbl")
public class Emoloyee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer eid;
	
	private String ename;
	 
	private Double esal;
	
	@OneToMany(mappedBy = "emp",cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<Address> addrList;

	/**
	 * @return the eid
	 */
	public Integer getEid() {
		return eid;
	}

	/**
	 * @param eid the eid to set
	 */
	public void setEid(Integer eid) {
		this.eid = eid;
	}

	/**
	 * @return the ename
	 */
	public String getEname() {
		return ename;
	}

	/**
	 * @param ename the ename to set
	 */
	public void setEname(String ename) {
		this.ename = ename;
	}

	/**
	 * @return the esal
	 */
	public Double getEsal() {
		return esal;
	}

	/**
	 * @param esal the esal to set
	 */
	public void setEsal(Double esal) {
		this.esal = esal;
	}

	/**
	 * @return the addrList
	 */
	public List<Address> getAddrList() {
		return addrList;
	}

	/**
	 * @param addrList the addrList to set
	 */
	public void setAddrList(List<Address> addrList) {
		this.addrList = addrList;
	}
	
	
}
