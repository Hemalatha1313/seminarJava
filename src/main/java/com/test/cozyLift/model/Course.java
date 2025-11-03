package com.test.cozyLift.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "COURSE")
public class Course {

	@Id
	@GeneratedValue
	private int id;
	private String courseName;
	private String instructorName;
	private String roomName;
	private String courseStartTime;
	private String courseEndTime;
	public Course() {
		super();
	}
	public Course(String courseName, String instructorName, String roomName, String courseStartTime,
			String courseEndTime) {
		super();
		this.courseName = courseName;
		this.instructorName = instructorName;
		this.roomName = roomName;
		this.courseStartTime = courseStartTime;
		this.courseEndTime = courseEndTime;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getInstructorName() {
		return instructorName;
	}
	public void setInstructorName(String instructorName) {
		this.instructorName = instructorName;
	}
	public String getRoomName() {
		return roomName;
	}
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}
	public String getCourseStartTime() {
		return courseStartTime;
	}
	public void setCourseStartTime(String courseStartTime) {
		this.courseStartTime = courseStartTime;
	}
	public String getCourseEndTime() {
		return courseEndTime;
	}
	public void setCourseEndTime(String courseEndTime) {
		this.courseEndTime = courseEndTime;
	}
	
	
}