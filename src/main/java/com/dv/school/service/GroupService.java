package com.dv.school.service;

import com.dv.school.dto.group.GroupCreateDto;
import com.dv.school.dto.group.GroupDto;
import com.dv.school.entity.Course;
import com.dv.school.entity.Group;
import com.dv.school.entity.Student;
import com.dv.school.mapper.GroupMapper;
import com.dv.school.repository.CourseRepository;
import com.dv.school.repository.GroupRepository;
import com.dv.school.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;


    private Group findGroupOrThrow(Long id){
        return groupRepository.findById(id)
                .orElseThrow();
    }

    private Course findCourseOrThrow(Long id){
        return courseRepository.findById(id)
                .orElseThrow();
    }

    private Set<Course> findCoursesOrThrow(Set<Long> courseIds) {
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


    @Transactional
    public GroupDto createGroup(GroupCreateDto dto) {
        Set<Course> courses = findCoursesOrThrow(dto.courseIds());

        Group group = groupMapper.toEntity(dto, courses);

        Group savedGroup = groupRepository.save(group);

        return groupMapper.toDto(savedGroup);
    }

    @Transactional(readOnly = true)
    public Page<GroupDto> findAllGroups(Pageable pageable) {
        return groupRepository.findAll(pageable)
                .map(groupMapper::toDto);
    }

    @Transactional(readOnly = true)
    public GroupDto findGroupById(Long id){
        return groupMapper.toDto(findGroupOrThrow(id));
    }

    @Transactional
    public GroupDto updateGroup(Long id, GroupCreateDto dto) {
        Group group = findGroupOrThrow(id);

        Set<Course> courses = findCoursesOrThrow(dto.courseIds());

        groupMapper.update(dto, courses, group);

        return groupMapper.toDto(group);
    }


    @Transactional
    public void deleteGroup(Long id){
        Group group = findGroupOrThrow(id);
        if (studentRepository.countStudentsWithOnlyGroup(id) > 0) {
            throw new RuntimeException();
        }
        for (Student student : group.getStudents()) {
            student.getGroups().remove(group);
        }

        groupRepository.delete(group);
    }

    @Transactional
    public GroupDto addGroupToCourse(Long groupId, Long courseId) {
        Group group = findGroupOrThrow(groupId);

        Course course = findCourseOrThrow(courseId);

        if (!group.getCourses().add(course)) {
            throw new IllegalStateException(
                    "Группа уже записана на этот курс"
            );
        }

        return groupMapper.toDto(group);
    }

    @Transactional
    public GroupDto removeGroupFromCourse(Long groupId, Long courseId) {
        Group group = findGroupOrThrow(groupId);

        Course course = findCourseOrThrow(courseId);

        if (!group.getCourses().remove(course)) {
            throw new IllegalStateException(
                    "Группа не записана на этот курс"
            );
        }

        return groupMapper.toDto(group);
    }
}
