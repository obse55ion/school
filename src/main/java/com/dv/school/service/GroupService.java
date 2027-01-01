package com.dv.school.service;

import com.dv.school.dto.group.GroupCreateDto;
import com.dv.school.dto.group.GroupDto;
import com.dv.school.entity.Course;
import com.dv.school.entity.Group;
import com.dv.school.entity.Student;
import com.dv.school.exception.BusinessConflictException;
import com.dv.school.mapper.GroupMapper;
import com.dv.school.repository.GroupRepository;
import com.dv.school.repository.StudentRepository;
import com.dv.school.utils.EntityFinder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final EntityFinder entityFinder;
    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;
    private final StudentRepository studentRepository;

    @Transactional
    public GroupDto createGroup(GroupCreateDto dto) {
        Set<Course> courses = entityFinder.findCoursesOrThrow(dto.courseIds());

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
        return groupMapper.toDto(entityFinder.findGroupOrThrow(id));
    }

    @Transactional
    public GroupDto updateGroup(Long id, GroupCreateDto dto) {
        Group group = entityFinder.findGroupOrThrow(id);

        Set<Course> courses = entityFinder.findCoursesOrThrow(dto.courseIds());

        groupMapper.update(dto, courses, group);

        return groupMapper.toDto(group);
    }

    @Transactional
    public void deleteGroup(Long id){
        Group group = entityFinder.findGroupOrThrow(id);
        if (studentRepository.countStudentsWithOnlyGroup(id) > 0) {
            throw new BusinessConflictException("Нельзя удалить группу, если студент останется без группы");
        }
        for (Student student : group.getStudents()) {
            student.getGroups().remove(group);
        }

        groupRepository.delete(group);
    }

    @Transactional
    public GroupDto addGroupToCourse(Long groupId, Long courseId) {
        Group group = entityFinder.findGroupOrThrow(groupId);

        Course course = entityFinder.findCourseOrThrow(courseId);

        if (!group.getCourses().add(course)) {
            throw new BusinessConflictException(
                    "Группа уже записана на этот курс"
            );
        }

        return groupMapper.toDto(group);
    }

    @Transactional
    public GroupDto removeGroupFromCourse(Long groupId, Long courseId) {
        Group group = entityFinder.findGroupOrThrow(groupId);

        Course course = entityFinder.findCourseOrThrow(courseId);

        if (!group.getCourses().remove(course)) {
            throw new BusinessConflictException(
                    "Группа не записана на этот курс"
            );
        }

        return groupMapper.toDto(group);
    }
}
