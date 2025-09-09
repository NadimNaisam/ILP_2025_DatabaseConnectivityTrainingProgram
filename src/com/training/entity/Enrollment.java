package com.training.entity;

import java.time.LocalDateTime;

public class Enrollment {
	private int id;
	private Employee employee;
	private Session session;
	private boolean completed;
	private LocalDateTime enrolledAt;
	
	
	public Enrollment(int id, Employee employee, Session session, boolean completed, LocalDateTime enrolledAt) {
		super();
		this.id = id;
		this.employee = employee;
		this.session = session;
		this.completed = completed;
		this.enrolledAt = enrolledAt;
	}

	
	public Enrollment() {
		super();
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Employee getEmployee() {
		return employee;
	}
	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
	public Session getSession() {
		return session;
	}
	public void setSession(Session session) {
		this.session = session;
	}
	public boolean isCompleted() {
		return completed;
	}
	public void setCompleted(boolean completed) {
		this.completed = completed;
	}
	public LocalDateTime getEnrolledAt() {
		return enrolledAt;
	}
	public void setEnrolledAt(LocalDateTime enrolledAt) {
		this.enrolledAt = enrolledAt;
	}

	
}
