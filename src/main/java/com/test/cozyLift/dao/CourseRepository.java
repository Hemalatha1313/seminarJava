package com.test.cozyLift.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.cozyLift.model.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {


}
