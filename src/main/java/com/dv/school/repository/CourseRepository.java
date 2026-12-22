package com.dv.school.repository;

import com.dv.school.entity.Course;
import com.dv.school.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
