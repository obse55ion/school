package com.dv.school.mapper;

import com.dv.school.dto.course.CourseCreateDto;
import com.dv.school.dto.course.CourseSummaryDto;
import com.dv.school.dto.group.GroupCreateDto;
import com.dv.school.dto.group.GroupSummaryDto;
import com.dv.school.dto.schedule.ScheduleCreateDto;
import com.dv.school.dto.student.StudentCreateDto;
import com.dv.school.dto.teacher.TeacherCreateDto;
import com.dv.school.dto.teacher.TeacherDto;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class SchoolMapperTest {

    private final StudentMapper students = Mappers.getMapper(StudentMapper.class);
    private final GroupMapper groups = Mappers.getMapper(GroupMapper.class);
    private final CourseMapper courses = Mappers.getMapper(CourseMapper.class);
    private final TeacherMapper teachers = Mappers.getMapper(TeacherMapper.class);
    private final ScheduleMapper schedules = Mappers.getMapper(ScheduleMapper.class);

    @Test
    void studentUpdatePreservesIdAndReplacesGroups() {
        var first = groups.toEntity(new GroupCreateDto("A", Set.of()), Set.of());
        first.setId(1L);
        var second = groups.toEntity(new GroupCreateDto("B", Set.of()), Set.of());
        second.setId(2L);
        var student = students.toEntity(new StudentCreateDto("Anna", "Lee", Set.of(1L)), Set.of(first));
        student.setId(3L);
        first.getStudents().add(student);

        assertEquals(Set.of(new GroupSummaryDto(1L, "A")), students.toDto(student).groups());
        students.update(new StudentCreateDto("Anna", "Kim", Set.of(2L)), Set.of(second), student);

        var result = students.toDto(student);
        assertEquals(3L, result.id());
        assertEquals("Kim", result.surname());
        assertEquals(Set.of(new GroupSummaryDto(2L, "B")), result.groups());
    }

    @Test
    void groupAndCourseResponsesStopAtSummaryFields() {
        var teacher = teachers.toEntity(new TeacherCreateDto("Alex", "Kim"));
        teacher.setId(1L);
        var course = courses.toEntity(new CourseCreateDto("Java", "Basics", 1L), teacher);
        course.setId(2L);
        teacher.getCourses().add(course);
        var group = groups.toEntity(new GroupCreateDto("A", Set.of(2L)), Set.of(course));
        course.getGroups().add(group);

        assertEquals(Set.of(new CourseSummaryDto(2L, "Java")), groups.toDto(group).courses());
        assertEquals(new TeacherDto(1L, "Alex", "Kim"), courses.toDto(course).teacher());
    }

    @Test
    void scheduleUsesStudyGroupAndFollowsCourseTeacher() {
        var first = teachers.toEntity(new TeacherCreateDto("Alex", "Kim"));
        first.setId(1L);
        var second = teachers.toEntity(new TeacherCreateDto("Anna", "Lee"));
        second.setId(2L);
        var java = courses.toEntity(new CourseCreateDto("Java", "Basics", 1L), first);
        java.setId(3L);
        var sql = courses.toEntity(new CourseCreateDto("SQL", "Basics", 2L), second);
        sql.setId(4L);
        var group = groups.toEntity(new GroupCreateDto("A", Set.of(3L, 4L)), Set.of(java, sql));
        group.setId(5L);
        var start = LocalDateTime.of(2026, 9, 1, 10, 0);
        var lesson = schedules.toEntity(new ScheduleCreateDto(5L, 3L, start, start.plusHours(1)), group, java);
        assertSame(first, lesson.getTeacher());

        schedules.update(new ScheduleCreateDto(5L, 4L, start, start.plusHours(2)), group, sql, lesson);

        var result = schedules.toDto(lesson);
        assertEquals(new GroupSummaryDto(5L, "A"), result.group());
        assertEquals(new CourseSummaryDto(4L, "SQL"), result.course());
        assertEquals(teachers.toDto(second), result.teacher());
        assertEquals(start.plusHours(2), result.endDate());
    }
}
