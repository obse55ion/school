package com.dv.school.repository;

import com.dv.school.entity.Schedule;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @EntityGraph(attributePaths = "teacher")
    List<Schedule> findAllByTeacherId(Long id);

}
