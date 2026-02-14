package entities;

public class Address {
	  private String email;
	  private String phone;

	  public Address() {
	  }

	  public Address(String email, String phone) {
	    this.email = email;
	    this.phone = phone;
	  }

	  public void setEmail(String email) {
	    this.email = email;
	  }

	  public String getEmail() {
	    return this.email;
	  }

	  public void setPhone(String phone) {
	    this.phone = phone;
	  }

	  public String getPhone() {
	    return this.phone;
	  }

	}

