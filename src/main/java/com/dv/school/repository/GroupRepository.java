package com.dv.school.repository;

import com.dv.school.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<Group, Long> {


    boolean existsByIdAndCoursesId(Long groupId, Long courseId);
}
