package com.dv.school.repository;

import com.dv.school.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Page<Student> findAllByGroupsId(Long groupId, Pageable pageable);

    @Query("""
        SELECT COUNT(s)
        FROM Student s
        JOIN s.groups g
        WHERE g.id = :groupId
        AND SIZE(s.groups) = 1
        """)
    long countStudentsWithOnlyGroup(@Param("groupId") Long groupId);
}
