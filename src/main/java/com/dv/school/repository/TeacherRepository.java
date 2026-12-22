package com.dv.school.repository;

import com.dv.school.entity.Schedule;
import com.dv.school.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

}
