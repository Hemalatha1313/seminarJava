package com.test.cozyLift.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Participant {

	@Id
	@GeneratedValue
	private int id;
	private String courseName;
	private String participantName;
	private String emailId;
	
	public Participant() {
		super();
	}

	public Participant(String courseName, String participantName, String emailId) {
		super();
		this.courseName = courseName;
		this.participantName = participantName;
		this.emailId = emailId;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getParticipantName() {
		return participantName;
	}
	public void setParticipantName(String participantName) {
		this.participantName = participantName;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	
}
