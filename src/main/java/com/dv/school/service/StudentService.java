package com.dv.school.service;

import com.dv.school.dto.student.StudentDto;
import com.dv.school.mapper.StudentMapper;
import com.dv.school.repository.GroupRepository;
import com.dv.school.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;

    private final StudentMapper studentMapper;

    public List<StudentDto> getStudentsByGroupId(Long groupId){
        return studentRepository.findAllByGroupsId(groupId)
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }

}
