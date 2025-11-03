package com.test.cozyLift.dao;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.test.cozyLift.model.Participant;

public interface ParticipantRepository extends CrudRepository<Participant, Integer> {

	List<Participant> findByCourseName(String courseName);
}
