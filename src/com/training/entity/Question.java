package com.training.entity;

public class Question {
	private int id;
	private String questionDesc;
	
	
	public Question(int id, String questionDesc) {
		super();
		this.id = id;
		this.questionDesc = questionDesc;
	}
	
	
	
	public Question() {
		super();
	}



	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getQuestionDesc() {
		return questionDesc;
	}
	public void setQuestionDesc(String questionDesc) {
		this.questionDesc = questionDesc;
	}
	
}
