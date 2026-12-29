package com.dv.school.utils;

import com.dv.school.entity.Course;
import com.dv.school.entity.Group;
import com.dv.school.entity.Schedule;
import com.dv.school.entity.Student;
import com.dv.school.entity.Teacher;
import com.dv.school.repository.CourseRepository;
import com.dv.school.repository.GroupRepository;
import com.dv.school.repository.ScheduleRepository;
import com.dv.school.repository.StudentRepository;
import com.dv.school.repository.TeacherRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class EntityFinder {

    private final CourseRepository courseRepository;
    private final GroupRepository groupRepository;
    private final ScheduleRepository scheduleRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public Student findStudentOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow();
    }

    public Set<Group> findGroupsOrThrow(Set<Long> groupIds) {
        if (groupIds == null || groupIds.isEmpty()) {
            throw new IllegalArgumentException(
                    "Студент должен состоять минимум в одной группе"
            );
        }

        Set<Group> groups = new HashSet<>(
                groupRepository.findAllById(groupIds)
        );

        if (groups.size() != groupIds.size()) {
            throw new EntityNotFoundException(
                    "Одна или несколько групп не найдены"
            );
        }

        return groups;
    }

    public Group findGroupOrThrow(Long id) {
        return groupRepository.findById(id)
                .orElseThrow();
    }

    public Course findCourseForGroupOrThrow(Long id) {
        return courseRepository.findById(id)
                .orElseThrow();
    }

    public Set<Course> findCoursesOrThrow(Set<Long> courseIds) {
        if (courseIds == null || courseIds.isEmpty()) {
            return new HashSet<>();
        }

        Set<Course> courses = new HashSet<>(
                courseRepository.findAllById(courseIds)
        );

        if (courses.size() != courseIds.size()) {
            throw new EntityNotFoundException(
                    "Один или несколько курсов не найдены"
            );
        }

        return courses;
    }

    public Course findCourseOrThrow(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Курс с id " + id + " не найден"
                ));
    }

    public Teacher findTeacherOrThrow(Long id) {
        if (id == null) {
            throw new IllegalArgumentException(
                    "Преподаватель обязателен"
            );
        }

        return teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Преподаватель с id " + id + " не найден"
                ));
    }

    public Schedule findScheduleOrThrow(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow();
    }
}
