package Abhirat_02.Binding;

public class User {
	
	private String name;
	
	private String email;
	
	private Long phno;           
	
	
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
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return the phNo
	 */
	public Long getPhno() {
		return phno;
	} 

	/**
	 * @param phNo the phNo to set
	 */
	public void setphno(Long phno) {
		this.phno = phno;
	}

	@Override
	public String toString() {
		return "User [" + (name != null ? "name=" + name + ", " : "") + (email != null ? "email=" + email + ", " : "")
				+ (phno != null ? "phNo=" + phno : "") + "]";
	}
	
	
	

}
