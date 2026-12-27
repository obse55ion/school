package com.dv.school.service;

import com.dv.school.mapper.GroupMapper;
import com.dv.school.repository.CourseRepository;
import com.dv.school.repository.GroupRepository;
import com.dv.school.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
}
