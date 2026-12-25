package com.dv.school.service;

import com.dv.school.dto.student.StudentDto;
import com.dv.school.mapper.StudentMapper;
import com.dv.school.repository.GroupRepository;
import com.dv.school.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;

    private final StudentMapper studentMapper;

    @Transactional(readOnly = true)
    public Page<StudentDto> getStudentsByGroupId(Long groupId, Pageable pageable){
        return studentRepository.findAllByGroupsId(groupId, pageable)
                .map(studentMapper::toDto);
    }


}
