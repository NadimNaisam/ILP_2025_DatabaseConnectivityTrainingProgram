package com.training.entity;

import java.time.LocalDateTime;

public class Feedback {
	private int id;
	private Evaluation evaluation;
	private Question question;
	private Answer answer;   // Enum in DB: Excellent, Very Good, Good, Average, Poor
	private LocalDateTime createdAt;
	
	public enum Answer {
        EXCELLENT("Excellent"),
        VERY_GOOD("Very Good"),
        GOOD("Good"),
        AVERAGE("Average"),
        POOR("Poor");

        private final String value;

        Answer(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        // Convert DB string to enum
        public static Answer fromString(String dbValue) {
            for (Answer ans : Answer.values()) {
                if (ans.value.equalsIgnoreCase(dbValue)) {
                    return ans;
                }
            }
            throw new IllegalArgumentException("Unknown answer: " + dbValue);
        }
    }

	public Feedback(int id, Evaluation evaluation, Question question, Answer answer, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.evaluation = evaluation;
		this.question = question;
		this.answer = answer;
		this.createdAt = createdAt;
	}

	public Feedback() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Evaluation getEvaluation() {
		return evaluation;
	}

	public void setEvaluation(Evaluation evaluation) {
		this.evaluation = evaluation;
	}

	public Question getQuestion() {
		return question;
	}

	public void setQuestion(Question question) {
		this.question = question;
	}

	public Answer getAnswer() {
		return answer;
	}

	public void setAnswer(Answer answer) {
		this.answer = answer;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
}
