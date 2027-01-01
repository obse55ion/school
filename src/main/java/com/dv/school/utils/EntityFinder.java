package com.dv.school.utils;

import com.dv.school.entity.*;
import com.dv.school.exception.InvalidRequestException;
import com.dv.school.exception.ResourceNotFoundException;
import com.dv.school.repository.*;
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
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Студент с id " + id + " не найден"
                ));
    }

    public Set<Group> findGroupsOrThrow(Set<Long> groupIds) {
        if (groupIds == null || groupIds.isEmpty()) {
            throw new InvalidRequestException(
                    "Студент должен состоять минимум в одной группе"
            );
        }

        Set<Group> groups = new HashSet<>(
                groupRepository.findAllById(groupIds)
        );

        if (groups.size() != groupIds.size()) {
            throw new ResourceNotFoundException(
                    "Одна или несколько групп не найдены"
            );
        }

        return groups;
    }

    public Group findGroupOrThrow(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Группа с id " + id + " не найдена"
                ));
    }

    public Set<Course> findCoursesOrThrow(Set<Long> courseIds) {
        if (courseIds == null || courseIds.isEmpty()) {
            return new HashSet<>();
        }

        Set<Course> courses = new HashSet<>(
                courseRepository.findAllById(courseIds)
        );

        if (courses.size() != courseIds.size()) {
            throw new ResourceNotFoundException(
                    "Один или несколько курсов не найдены"
            );
        }

        return courses;
    }

    public Course findCourseOrThrow(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с id " + id + " не найден"
                ));
    }

    public Teacher findTeacherOrThrow(Long id) {
        if (id == null) {
            throw new InvalidRequestException(
                    "Преподаватель обязателен"
            );
        }

        return teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Преподаватель с id " + id + " не найден"
                ));
    }

    public Schedule findScheduleOrThrow(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Занятие с id " + id + " не найдено"
                ));
    }
}
