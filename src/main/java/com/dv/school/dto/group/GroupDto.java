package com.dv.school.dto.group;

import com.dv.school.entity.Student;

public record GroupDto(
        String name,
        Student student) {

}
