package Abhirat_13.entity;

import java.util.EmptyStackException;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "addr_tbl")
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer addrIdInteger ;
	
	private String city;
	
	private String state;
	
	private String country;
	 
	private String type;
	
	@ManyToOne
	@JoinColumn(name = "eid")
	private Emoloyee emp;


	/**
	 * @return the addrIdInteger
	 */
	public Integer getAddrIdInteger() {
		return addrIdInteger;
	}


	/**
	 * @param addrIdInteger the addrIdInteger to set
	 */
	public void setAddrIdInteger(Integer addrIdInteger) {
		this.addrIdInteger = addrIdInteger;
	}


	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}


	/**
	 * @param city the city to set
	 */
	public void setCity(String city) {
		this.city = city;
	}


	/**
	 * @return the state
	 */
	public String getState() {
		return state;
	}


	/**
	 * @param state the state to set
	 */
	public void setState(String state) {
		this.state = state;
	}


	/**
	 * @return the country
	 */
	public String getCountry() {
		return country;
	}


	/**
	 * @param country the country to set
	 */
	public void setCountry(String country) {
		this.country = country;
	}


	/**
	 * @return the emp
	 */
	public Emoloyee getEmp() {
		return emp;
	}


	/**
	 * @param emp the emp to set
	 */
	public void setEmp(Emoloyee emp) {
		this.emp = emp;
	}


	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}


	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}
	
	
	
	
	
	

}
