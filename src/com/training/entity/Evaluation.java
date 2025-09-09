package com.training.entity;

public class Evaluation {
	private int id;
	private Enrollment enrollment;
	private double empSessRating;   // 1–5
	private String descFeedback;
	
	
	public Evaluation(int id, Enrollment enrollment, int empSessRating, String descFeedback) {
		super();
		this.id = id;
		this.enrollment = enrollment;
		this.empSessRating = empSessRating;
		this.descFeedback = descFeedback;
	}
	

	
	public Evaluation() {
		super();
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Enrollment getEnrollment() {
		return enrollment;
	}
	public void setEnrollment(Enrollment enrollment) {
		this.enrollment = enrollment;
	}
	public double getEmpSessRating() {
		return empSessRating;
	}
	public void setEmpSessRating(double d) {
		this.empSessRating = d;
	}
	public String getDescFeedback() {
		return descFeedback;
	}
	public void setDescFeedback(String descFeedback) {
		this.descFeedback = descFeedback;
	}

	
}
