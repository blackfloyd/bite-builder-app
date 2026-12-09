package com.food.model;

import java.sql.Timestamp;

public class User {
	private int userId;
	private String userName;
	private String email;
	private String password;
	private String address;
	private long phoneNumber;
	private Timestamp createdDate;
	private Timestamp lastLoginDate;
	
	public User() {
		
	}
	
	
	public User(String userName, String email, String password, String address, long phoneNumber, Timestamp createdDate,
			Timestamp lastLoginDate) {
		this.userName = userName;
		this.email = email;
		this.password = password;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.createdDate = createdDate;
		this.lastLoginDate = lastLoginDate;
	}


	public User(int userId, String userName, String email, String password, String address, long phoneNumber,
			Timestamp createdDate, Timestamp lastLoginDate) {
		this.userId = userId;
		this.userName = userName;
		this.email = email;
		this.password = password;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.createdDate = createdDate;
		this.lastLoginDate = lastLoginDate;
	}
	

	public User(String userName, String email, String password, String address, long phoneNumber) {
		this.userName = userName;
		this.email = email;
		this.password = password;
		this.address = address;
		this.phoneNumber = phoneNumber;
	}


	public int getUserId() {
		return userId;
	}


	public void setUserId(int userId) {
		this.userId = userId;
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public long getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


	public Timestamp getCreatedDate() {
		return createdDate;
	}


	public void setCreatedDate(Timestamp createdDate) {
		this.createdDate = createdDate;
	}


	public Timestamp getLastLoginDate() {
		return lastLoginDate;
	}


	public void setLastLoginDate(Timestamp lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}
    

	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", email=" + email + ", password=" + password
				+ ", address=" + address + ", phoneNumber=" + phoneNumber + ", createdDate=" + createdDate
				+ ", lastLoginDate=" + lastLoginDate + "]";
	}


	public static void main(String[] args) {
		
	}

}
