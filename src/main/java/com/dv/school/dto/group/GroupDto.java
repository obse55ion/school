package com.dv.school.dto.group;

import com.dv.school.entity.Student;

import java.util.List;

public record GroupDto(
        String name,
        List<Student> student) {

}
