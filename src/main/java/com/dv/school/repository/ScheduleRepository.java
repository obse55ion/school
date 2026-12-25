package com.dv.school.repository;

import com.dv.school.entity.Schedule;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @EntityGraph(attributePaths = "teacher")
    List<Schedule> findAllByTeacherId(Long id);

    @EntityGraph(attributePaths = "group")
    List<Schedule> findAllByGroupId(Long id);

    @Query("SELECT s FROM Schedule s " +
            "JOIN FETCH s.study_groups " +
            "JOIN FETCH s.teacher " +
            "JOIN FETCH s.course")
    List<Schedule> findAllWithDetails();

}
