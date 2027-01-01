package com.dv.school.service;

import com.dv.school.dto.teacher.TeacherCreateDto;
import com.dv.school.dto.teacher.TeacherDto;
import com.dv.school.entity.Teacher;
import com.dv.school.exception.BusinessConflictException;
import com.dv.school.mapper.TeacherMapper;
import com.dv.school.repository.CourseRepository;
import com.dv.school.repository.TeacherRepository;
import com.dv.school.utils.EntityFinder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final EntityFinder entityFinder;
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;
    private final CourseRepository courseRepository;

    @Transactional
    public TeacherDto createTeacher(TeacherCreateDto teacherCreateDto) {
        Teacher teacher = teacherMapper.toEntity(teacherCreateDto);
        Teacher savedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toDto(savedTeacher);
    }

    @Transactional(readOnly = true)
    public TeacherDto getTeacherById(Long id) {
        Teacher teacher = entityFinder.findTeacherOrThrow(id);
        return teacherMapper.toDto(teacher);
    }

    @Transactional(readOnly = true)
    public Page<TeacherDto> getAllTeachers(Pageable pageable) {
        return teacherRepository.findAll(pageable)
                .map(teacherMapper::toDto);
    }

    @Transactional
    public TeacherDto updateTeacher(Long id, TeacherCreateDto dto) {
        Teacher teacher = entityFinder.findTeacherOrThrow(id);

        teacherMapper.update(dto, teacher);

        return teacherMapper.toDto(teacher);
    }

    @Transactional
    public void deleteTeacher(Long id) {
        Teacher teacher = entityFinder.findTeacherOrThrow(id);
        if (courseRepository.existsByTeacherId(id)) {
            throw new BusinessConflictException("Нельзя удалить преподавателя, пока за ним закреплены курсы");
        }
        teacherRepository.delete(teacher);
    }
}
