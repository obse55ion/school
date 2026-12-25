package com.dv.school.repository;

import com.dv.school.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @EntityGraph(attributePaths = {"studyGroup", "teacher", "course"})
    Page<Schedule> findAllByTeacherId(
            Long teacherId,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {"studyGroup", "teacher", "course"})
    Page<Schedule> findAllByStudyGroupId(
            Long groupId,
            Pageable pageable
    );

    @Modifying
    @Query("""
        DELETE FROM Schedule s
        WHERE s.endDate < :date
        """)
    int deleteOldSchedules(@Param("date") LocalDateTime date);

    @Override
    @EntityGraph(attributePaths = {"studyGroup", "teacher", "course"})
    Page<Schedule> findAll (Pageable pageable);
}
