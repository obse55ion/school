package com.dv.school.service;

import com.dv.school.dto.teacher.TeacherCreateDto;
import com.dv.school.dto.teacher.TeacherDto;
import com.dv.school.entity.Teacher;
import com.dv.school.mapper.TeacherMapper;
import com.dv.school.repository.CourseRepository;
import com.dv.school.repository.TeacherRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TeacherService {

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
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow();
        return teacherMapper.toDto(teacher);
    }

    @Transactional(readOnly = true)
    public Page<TeacherDto> getAllTeachers(Pageable pageable) {
        return teacherRepository.findAll(pageable)
                .map(teacherMapper::toDto);
    }

    @Transactional
    public TeacherDto updateTeacher(Long id, TeacherCreateDto dto) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Преподаватель с id " + id + " не найден"
                ));

        teacherMapper.update(dto, teacher);

        return teacherMapper.toDto(teacher);
    }

    @Transactional
    public void deleteTeacher(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new RuntimeException();
        }
        if (courseRepository.existsByTeacherId(id)) {
            throw new RuntimeException();
        }
        teacherRepository.deleteById(id);
    }
}
