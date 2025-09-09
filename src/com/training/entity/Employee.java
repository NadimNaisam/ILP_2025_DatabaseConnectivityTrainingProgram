package com.training.entity;

import java.time.LocalDateTime;

public class Employee {

	private int id;
    private String name;
    private String designation;
    private long phone;
    private LocalDateTime createdAt;
    
    
	public Employee(int id, String name, String designation, long phone, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.designation = designation;
		this.phone = phone;
		this.createdAt = createdAt;
	}

	

	public Employee() {
		super();
	}



	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDesignation() {
		return designation;
	}


	public void setDesignation(String designation) {
		this.designation = designation;
	}


	public long getPhone() {
		return phone;
	}


	public void setPhone(long phone) {
		this.phone = phone;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}



	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", designation=" + designation + ", phone=" + phone
				+ ", createdAt=" + createdAt + "]";
	}
    
    
    
}
