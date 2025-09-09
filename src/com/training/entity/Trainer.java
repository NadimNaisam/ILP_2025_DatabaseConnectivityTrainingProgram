package com.training.entity;

import java.time.LocalDateTime;

public class Trainer {
	private int id;
    private String name;
    private long phone;
    private int experienceYears;
    private double trainerRating;
    private LocalDateTime createdAt;
    
    
	public Trainer(int id, String name, long phone, int experienceYears, int trainerRating, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.experienceYears = experienceYears;
		this.trainerRating = trainerRating;
		this.createdAt = createdAt;
	}
	
	
	
	
	public Trainer() {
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
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public int getExperienceYears() {
		return experienceYears;
	}
	public void setExperienceYears(int experienceYears) {
		this.experienceYears = experienceYears;
	}
	public double getTrainerRating() {
		return trainerRating;
	}
	public void setTrainerRating(double d) {
		this.trainerRating = d;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
}
