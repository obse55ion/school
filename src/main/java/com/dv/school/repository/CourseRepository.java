package com.dv.school.repository;

import com.dv.school.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;


public interface CourseRepository extends JpaRepository<Course, Long> {

    boolean existsByTeacherId(Long teacherId);

    Page<Course> findAllByTeacherId(Long teacherId, Pageable pageable);

}
