package com.training.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TrainingProgram {
	private int id;
    private String title;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private double programRating;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<Session> sessions = new ArrayList<>();
	public TrainingProgram(int id, String title, String description, LocalDate startDate, LocalDate endDate,
			double programRating, LocalDateTime createdAt, LocalDateTime updatedAt, List<Session> sessions) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.startDate = startDate;
		this.endDate = endDate;
		this.programRating = programRating;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.sessions = sessions;
	}
	public TrainingProgram() {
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public double getProgramRating() {
		return programRating;
	}
	public void setProgramRating(double programRating) {
		this.programRating = programRating;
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
	public List<Session> getSessions() {
		return sessions;
	}
	public void setSessions(List<Session> sessions) {
		this.sessions = sessions;
	}
    
    
	
    
}
