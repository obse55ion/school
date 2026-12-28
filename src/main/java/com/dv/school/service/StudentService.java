package com.dv.school.service;

import com.dv.school.dto.student.StudentCreateDto;
import com.dv.school.dto.student.StudentDto;
import com.dv.school.entity.Group;
import com.dv.school.entity.Student;
import com.dv.school.mapper.StudentMapper;
import com.dv.school.repository.GroupRepository;
import com.dv.school.repository.StudentRepository;
import com.dv.school.utils.EntityFinder;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final EntityFinder entityFinder;
    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final StudentMapper studentMapper;

    @Transactional
    public StudentDto create(StudentCreateDto studentCreateDto){
        Set<Group> groups = entityFinder.findGroupsOrThrow(studentCreateDto.groupId());

        Student student = studentMapper.toEntity(studentCreateDto, groups);
        Student saveStudent = studentRepository.save(student);

        return studentMapper.toDto(saveStudent);
    }

    @Transactional
    public StudentDto updateStudent(Long id, StudentCreateDto dto) {
        Student student = entityFinder.findStudentOrThrow(id);

        Set<Group> groups = entityFinder.findGroupsOrThrow(dto.groupId());

        studentMapper.update(dto, groups, student);

        return studentMapper.toDto(student);
    }

    @Transactional(readOnly = true)
    public Page<StudentDto> getStudentsByGroupId(Long groupId, Pageable pageable){
        return studentRepository.findAllByGroupsId(groupId, pageable)
                .map(studentMapper::toDto);
    }

    @Transactional(readOnly = true)
    public StudentDto getStudentById(Long id) {
        return studentMapper.toDto(entityFinder.findStudentOrThrow(id));
    }

    @Transactional(readOnly = true)
    public Page<StudentDto> getAllStudent(Pageable pageable){
        return studentRepository.findAll(pageable)
                .map(studentMapper::toDto);
    }

    @Transactional
    public void deleteStudent(Long id){
        Student student = entityFinder.findStudentOrThrow(id);
        studentRepository.deleteById(student.getId());
    }

    @Transactional
    public StudentDto addStudentToGroup(Long studentId, Long groupId) {
        Student student = entityFinder.findStudentOrThrow(studentId);

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Группа с id " + groupId + " не найдена"
                ));

        if (!student.getGroups().add(group)) {
            throw new IllegalStateException(
                    "Студент уже состоит в этой группе"
            );
        }

        return studentMapper.toDto(student);
    }

    @Transactional
    public StudentDto removeStudentFromGroup(Long studentId, Long groupId) {
        Student student = entityFinder.findStudentOrThrow(studentId);
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Группа с id " + groupId + " не найдена"
                ));
        if (!student.getGroups().contains(group)) {
            throw new IllegalStateException(
                    "Студент не состоит в этой группе"
            );
        }
        if (student.getGroups().size() == 1) {
            throw new IllegalStateException(
                    "Нельзя исключить студента из последней группы"
            );
        }
        student.getGroups().remove(group);

        return studentMapper.toDto(student);
    }

}
