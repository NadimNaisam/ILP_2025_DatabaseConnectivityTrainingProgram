package com.training.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Session {
	private int id;
    private String title;
    private TrainingProgram program;
    private Trainer trainer;
    private LocalDate sessionDate;
    private double rating;
    private int duration;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    
	public Session(int id, String title, TrainingProgram program, Trainer trainer, LocalDate sessionDate, int rating,
			int duration, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.title = title;
		this.program = program;
		this.trainer = trainer;
		this.sessionDate = sessionDate;
		this.rating = rating;
		this.duration = duration;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	
	public Session() {
		super();
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public TrainingProgram getProgram() {
		return program;
	}
	public void setProgram(TrainingProgram program) {
		this.program = program;
	}
	public Trainer getTrainer() {
		return trainer;
	}
	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}
	public LocalDate getSessionDate() {
		return sessionDate;
	}
	public void setSessionDate(LocalDate sessionDate) {
		this.sessionDate = sessionDate;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double d) {
		this.rating = d;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
    
    
}
