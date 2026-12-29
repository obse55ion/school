package com.dv.school.service;

import com.dv.school.dto.course.CourseCreateDto;
import com.dv.school.dto.course.CourseDto;
import com.dv.school.entity.Course;
import com.dv.school.entity.Group;
import com.dv.school.entity.Teacher;
import com.dv.school.mapper.CourseMapper;
import com.dv.school.repository.CourseRepository;
import com.dv.school.repository.ScheduleRepository;
import com.dv.school.utils.EntityFinder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final EntityFinder entityFinder;
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final ScheduleRepository scheduleRepository;

    @Transactional
    public CourseDto createCourse(CourseCreateDto courseCreateDto) {
        Teacher teacher = entityFinder.findTeacherOrThrow(courseCreateDto.teacherId());

        Course course = courseMapper.toEntity(courseCreateDto, teacher);
        Course savedCourse = courseRepository.save(course);
        return courseMapper.toDto(savedCourse);
    }

    @Transactional(readOnly = true)
    public Page<CourseDto> findAllCourse(Pageable pageable) {
        return courseRepository.findAll(pageable)
                .map(courseMapper::toDto);
    }

    @Transactional(readOnly = true)
    public CourseDto findCourseById(Long id) {
        return courseMapper.toDto(entityFinder.findCourseOrThrow(id));
    }

    @Transactional(readOnly = true)
    public Page<CourseDto> findAllByTeacherId(Long teacherId, Pageable pageable) {
        entityFinder.findTeacherOrThrow(teacherId);

        return courseRepository.findAllByTeacherId(teacherId, pageable)
                .map(courseMapper::toDto);
    }

    @Transactional
    public CourseDto updateCourse(Long id, CourseCreateDto dto) {
        Course course = entityFinder.findCourseOrThrow(id);
        Teacher teacher = entityFinder.findTeacherOrThrow(dto.teacherId());

        boolean teacherChanged = !course.getTeacher()
                .getId()
                .equals(teacher.getId());

        courseMapper.update(dto, teacher, course);

        if (teacherChanged) {
            scheduleRepository.updateTeacherForFutureSchedules(
                    course.getId(),
                    teacher,
                    LocalDateTime.now()
            );
        }

        return courseMapper.toDto(course);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = entityFinder.findCourseOrThrow(id);

        for (Group group : course.getGroups()) {
            group.getCourses().remove(course);
        }
        courseRepository.delete(course);
    }

}
