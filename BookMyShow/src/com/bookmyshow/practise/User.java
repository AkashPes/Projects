package com.bookmyshow.practise;

//POJO Class

public class User {
	//userId, name, email, phoneNumber, password
	
	private int UserId;
	private String name;
	private String email;
	private int PhoneNo; 
	private String password;
	
	//Constructor injection 
	public User(int userId, String name, String email, int phoneNo, String password) {
		super();
		UserId = userId;
		this.name = name;
		this.email = email;
		PhoneNo = phoneNo;
		this.password = password;
	}

	//Getters & setters 
	public int getUserId() {
		return UserId;
	}

	public void setUserId(int userId) {
		UserId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getPhoneNo() {
		return PhoneNo;
	}

	public void setPhoneNo(int phoneNo) {
		PhoneNo = phoneNo;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	} 
		
}
