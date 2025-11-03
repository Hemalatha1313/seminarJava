package com.test.cozyLift.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.cozyLift.dao.CourseRepository;
import com.test.cozyLift.dao.ParticipantRepository;
import com.test.cozyLift.model.Course;
import com.test.cozyLift.model.Participant;

@RestController
@CrossOrigin(origins = "*")
public class SeminarController {

	@Autowired
	private CourseRepository courseRepository;
	
	@Autowired
	private ParticipantRepository participantRepository;
	
	@PostMapping("/registerCourse")
	public String registerCourse(@RequestBody Course course) {
		courseRepository.save(course);
		return "Course is registered successfully";
	}
	
	@GetMapping("/getAllCourses")
	public List<Course> getAllCourses() {
		return courseRepository.findAll();
	}

	@PostMapping("/registerParticipant")
	public String saveParticipant(@RequestBody Participant participant) {
		participantRepository.save(participant);
		return "Participant is registered successfully";
	}
	
	@GetMapping("/getParticipants/{courseName}")
	public List<Participant> getParticipantByCourse(@PathVariable String courseName) {
		return participantRepository.findByCourseName(courseName);
	}
}
